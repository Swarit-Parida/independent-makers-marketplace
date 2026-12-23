package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.exception.DuplicateSellerProfileEmailException;
import edu.sst.independentmakersmarketplace.exception.InvalidRequestException;
import edu.sst.independentmakersmarketplace.exception.SellerProfileNotFoundException;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@Transactional
public class SellerProfileService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final SellerProfileRepository sellerProfileRepository;

    public SellerProfileService(SellerProfileRepository sellerProfileRepository) {
        this.sellerProfileRepository = sellerProfileRepository;
    }

    public SellerProfileResponse create(SellerProfileCreateRequest request) {
        String shopName = validateText(request.shopName(), "shopName", 2, 100);
        String email = validateEmail(request.email());
        String description = validateText(request.description(), "description", 5, 1000);
        LinkedHashSet<String> tags = cleanTags(request.tags());

        ensureEmailAvailable(email, null);

        SellerProfile profile = new SellerProfile();
        profile.setShopName(shopName);
        profile.setEmail(email);
        profile.setDescription(description);
        profile.setTags(tags);
        return toResponse(saveProfile(profile));
    }

    @Transactional(readOnly = true)
    public SellerProfilePageResponse findAll(int page, int size) {
        Pageable pageable = pageable(page, size);
        return toPageResponse(sellerProfileRepository.findAll(pageable));
    }

    @Transactional(readOnly = true)
    public SellerProfileResponse findById(Long id) {
        return toResponse(getProfile(id));
    }

    public SellerProfileResponse replace(Long id, SellerProfileReplaceRequest request) {
        SellerProfile profile = getProfile(id);

        String shopName = validateText(request.shopName(), "shopName", 2, 100);
        String email = validateEmail(request.email());
        String description = validateText(request.description(), "description", 5, 1000);
        LinkedHashSet<String> tags = cleanTags(request.tags());
        ensureEmailAvailable(email, id);

        profile.setShopName(shopName);
        profile.setEmail(email);
        profile.setDescription(description);
        profile.setTags(tags);
        return toResponse(saveProfile(profile));
    }

    public SellerProfileResponse patch(Long id, SellerProfilePatchRequest request) {
        SellerProfile profile = getProfile(id);

        String shopName = null;
        String email = null;
        String description = null;
        LinkedHashSet<String> tags = null;

        if (request.isShopNameProvided()) {
            shopName = validateText(request.getShopName(), "shopName", 2, 100);
        }
        if (request.isEmailProvided()) {
            email = validateEmail(request.getEmail());
            ensureEmailAvailable(email, id);
        }
        if (request.isDescriptionProvided()) {
            description = validateText(request.getDescription(), "description", 5, 1000);
        }
        if (request.isTagsProvided()) {
            tags = cleanTags(request.getTags());
        }

        if (shopName != null) profile.setShopName(shopName);
        if (email != null) profile.setEmail(email);
        if (description != null) profile.setDescription(description);
        if (tags != null) profile.setTags(tags);

        if (!request.isShopNameProvided() && !request.isEmailProvided()
                && !request.isDescriptionProvided() && !request.isTagsProvided()) {
            return toResponse(profile);
        }
        return toResponse(saveProfile(profile));
    }

    @Transactional(readOnly = true)
    public SellerProfilePageResponse searchByTag(String tag, int page, int size) {
        String cleanTag = validateText(tag, "tag", 1, 40);
        return toPageResponse(sellerProfileRepository.findDistinctByTag(
                cleanTag, pageable(page, size)));
    }

    private SellerProfile getProfile(Long id) {
        return sellerProfileRepository.findById(id)
                .orElseThrow(() -> new SellerProfileNotFoundException(
                        "Seller profile with ID " + id + " was not found"));
    }

    private SellerProfileResponse toResponse(SellerProfile profile) {
        return new SellerProfileResponse(profile.getId(), profile.getShopName(),
                profile.getEmail(), profile.getDescription(),
                new LinkedHashSet<>(profile.getTags()));
    }

    private SellerProfilePageResponse toPageResponse(Page<SellerProfile> result) {
        boolean empty = result.getTotalElements() == 0;
        return new SellerProfilePageResponse(
                result.getContent().stream().map(this::toResponse).toList(),
                result.getNumber(), result.getSize(), result.getTotalElements(),
                result.getTotalPages(), empty || result.isFirst(), empty || result.isLast());
    }

    private Pageable pageable(int page, int size) {
        if (page < 0) throw new InvalidRequestException("page must be 0 or greater");
        if (size < 1 || size > 100) throw new InvalidRequestException("size must be between 1 and 100");
        return PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
    }

    private String validateText(String value, String field, int min, int max) {
        if (!StringUtils.hasText(value)) {
            throw new InvalidRequestException(field + " must not be blank");
        }
        String trimmed = value.trim();
        if (trimmed.length() < min || trimmed.length() > max) {
            throw new InvalidRequestException(field + " must contain " + min + " to " + max
                    + " characters after trimming");
        }
        return trimmed;
    }

    private String validateEmail(String value) {
        if (!StringUtils.hasText(value)) {
            throw new InvalidRequestException("email must not be blank");
        }
        String email = value.trim().toLowerCase(Locale.ROOT);
        if (email.length() > 254 || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidRequestException("email must be a valid email address of at most 254 characters");
        }
        return email;
    }

    private LinkedHashSet<String> cleanTags(Set<String> values) {
        if (values == null) throw new InvalidRequestException("tags is required");
        if (values.size() > 10) throw new InvalidRequestException("tags must contain at most 10 items");
        LinkedHashSet<String> cleaned = new LinkedHashSet<>();
        for (String value : values) {
            if (!StringUtils.hasText(value)) throw new InvalidRequestException("tags cannot contain blank values");
            String tag = value.trim();
            if (tag.length() > 40) throw new InvalidRequestException("each tag must be at most 40 characters");
            cleaned.add(tag);
        }
        return cleaned;
    }

    private void ensureEmailAvailable(String email, Long currentId) {
        sellerProfileRepository.findByEmailIgnoreCase(email)
                .filter(existing -> currentId == null || !existing.getId().equals(currentId))
                .ifPresent(existing -> {
                    throw new DuplicateSellerProfileEmailException(
                            "Contact email already belongs to another seller profile");
                });
    }

    private SellerProfile saveProfile(SellerProfile profile) {
        try {
            return sellerProfileRepository.saveAndFlush(profile);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateSellerProfileEmailException(
                    "Contact email already belongs to another seller profile");
        }
    }
}
