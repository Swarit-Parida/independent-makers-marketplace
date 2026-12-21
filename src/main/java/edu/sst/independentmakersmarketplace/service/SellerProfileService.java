package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.util.StringUtils;

@Service
@Transactional
public class SellerProfileService {

    private final SellerProfileRepository sellerProfileRepository;

    public SellerProfileService(SellerProfileRepository sellerProfileRepository) {
        this.sellerProfileRepository = sellerProfileRepository;
    }

    public SellerProfileResponse create(SellerProfileCreateRequest request) {
        String email = normalizeEmail(request.email());
        if (sellerProfileRepository.findByEmailIgnoreCase(email).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Contact email already exists");
        }

        SellerProfile profile = new SellerProfile();
        profile.setShopName(request.shopName().trim());
        profile.setEmail(email);
        profile.setDescription(request.description().trim());
        profile.setTags(cleanTags(request.tags()));
        return toResponse(sellerProfileRepository.save(profile));
    }

    @Transactional(readOnly = true)
    public List<SellerProfileResponse> findAll() {
        return sellerProfileRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public SellerProfileResponse findById(Long id) {
        return toResponse(getProfile(id));
    }

    public SellerProfileResponse replace(Long id, SellerProfileReplaceRequest request) {
        SellerProfile profile = getProfile(id);
        String email = normalizeEmail(request.email());
        sellerProfileRepository.findByEmailIgnoreCase(email)
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Contact email already exists");
                });

        profile.setShopName(request.shopName().trim());
        profile.setEmail(email);
        profile.setDescription(request.description().trim());
        profile.setTags(cleanTags(request.tags()));
        return toResponse(sellerProfileRepository.save(profile));
    }

    public SellerProfileResponse patch(Long id, SellerProfilePatchRequest request) {
        SellerProfile profile = getProfile(id);

        if (request.shopName() != null) {
            requireText(request.shopName(), "shopName");
            profile.setShopName(request.shopName().trim());
        }
        if (request.email() != null) {
            requireText(request.email(), "email");
            String email = normalizeEmail(request.email());
            if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid email");
            }
            sellerProfileRepository.findByEmailIgnoreCase(email)
                    .filter(existing -> !existing.getId().equals(id))
                    .ifPresent(existing -> {
                        throw new ResponseStatusException(HttpStatus.CONFLICT, "Contact email already exists");
                    });
            profile.setEmail(email);
        }
        if (request.description() != null) {
            requireText(request.description(), "description");
            profile.setDescription(request.description().trim());
        }
        if (request.tags() != null) {
            if (request.tags().isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tags cannot be empty");
            }
            profile.setTags(cleanTags(request.tags()));
        }
        return toResponse(sellerProfileRepository.save(profile));
    }

    @Transactional(readOnly = true)
    public List<SellerProfileResponse> searchByTag(String tag) {
        if (!StringUtils.hasText(tag)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tag is required");
        }
        return sellerProfileRepository.findDistinctByTag(tag.trim())
                .stream().map(this::toResponse).toList();
    }

    private SellerProfile getProfile(Long id) {
        return sellerProfileRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller profile not found"));
    }

    private SellerProfileResponse toResponse(SellerProfile profile) {
        return new SellerProfileResponse(profile.getId(), profile.getShopName(),
                profile.getEmail(), profile.getDescription(), new LinkedHashSet<>(profile.getTags()));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private LinkedHashSet<String> cleanTags(java.util.Set<String> tags) {
        LinkedHashSet<String> cleaned = new LinkedHashSet<>();
        for (String tag : tags) {
            if (!StringUtils.hasText(tag)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tags cannot contain blank values");
            }
            cleaned.add(tag.trim());
        }
        return cleaned;
    }

    private void requireText(String value, String field) {
        if (!StringUtils.hasText(value)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " cannot be blank");
        }
    }
}
