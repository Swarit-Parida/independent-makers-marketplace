package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.Product;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.exception.InvalidRequestException;
import edu.sst.independentmakersmarketplace.exception.ProductNotFoundException;
import edu.sst.independentmakersmarketplace.exception.SellerProfileNotFoundException;
import edu.sst.independentmakersmarketplace.repository.ProductRepository;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import java.util.LinkedHashSet;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final SellerProfileRepository sellerProfileRepository;

    public ProductService(ProductRepository productRepository,
                          SellerProfileRepository sellerProfileRepository) {
        this.productRepository = productRepository;
        this.sellerProfileRepository = sellerProfileRepository;
    }

    public ProductResponse create(ProductCreateRequest request) {
        String name = validateText(request.name(), "name", 2, 100);
        String description = validateText(request.description(), "description", 5, 1000);
        LinkedHashSet<String> tags = cleanTags(request.tags());
        SellerProfile owner = getOwner(request.ownerId());

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setTags(tags);
        product.setOwner(owner);
        return toResponse(productRepository.saveAndFlush(product));
    }

    @Transactional(readOnly = true)
    public ProductPageResponse findAll(int page, int size) {
        return toPageResponse(productRepository.findAll(pageable(page, size)));
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return toResponse(getProduct(id));
    }

    public ProductResponse replace(Long id, ProductReplaceRequest request) {
        Product product = getProduct(id);
        String name = validateText(request.name(), "name", 2, 100);
        String description = validateText(request.description(), "description", 5, 1000);
        LinkedHashSet<String> tags = cleanTags(request.tags());
        SellerProfile owner = getOwner(request.ownerId());

        product.setName(name);
        product.setDescription(description);
        product.setTags(tags);
        product.setOwner(owner);
        return toResponse(productRepository.saveAndFlush(product));
    }

    public ProductResponse patch(Long id, ProductPatchRequest request) {
        Product product = getProduct(id);

        String name = null;
        String description = null;
        LinkedHashSet<String> tags = null;
        SellerProfile owner = null;

        if (request.isNameProvided()) {
            name = validateText(request.getName(), "name", 2, 100);
        }
        if (request.isDescriptionProvided()) {
            description = validateText(request.getDescription(), "description", 5, 1000);
        }
        if (request.isTagsProvided()) {
            tags = cleanTags(request.getTags());
        }
        if (request.isOwnerIdProvided()) {
            if (request.getOwnerId() == null || request.getOwnerId() <= 0) {
                throw new InvalidRequestException("ownerId must be a positive integer");
            }
            owner = getOwner(request.getOwnerId());
        }

        if (name != null) product.setName(name);
        if (description != null) product.setDescription(description);
        if (tags != null) product.setTags(tags);
        if (owner != null) product.setOwner(owner);

        if (!request.isNameProvided() && !request.isDescriptionProvided()
                && !request.isTagsProvided() && !request.isOwnerIdProvided()) {
            return toResponse(product);
        }
        return toResponse(productRepository.saveAndFlush(product));
    }

    @Transactional(readOnly = true)
    public ProductPageResponse searchByTag(String tag, int page, int size) {
        String cleanTag = validateText(tag, "tag", 1, 40);
        return toPageResponse(productRepository.findDistinctByTag(
                cleanTag, pageable(page, size)));
    }

    @Transactional(readOnly = true)
    public ProductPageResponse findByOwnerId(Long ownerId, int page, int size) {
        getOwner(ownerId);
        return toPageResponse(productRepository.findByOwner_Id(ownerId, pageable(page, size)));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product with ID " + id + " was not found"));
    }

    private SellerProfile getOwner(Long ownerId) {
        if (ownerId == null || ownerId <= 0) {
            throw new InvalidRequestException("ownerId must be a positive integer");
        }
        return sellerProfileRepository.findById(ownerId)
                .orElseThrow(() -> new SellerProfileNotFoundException(
                        "Seller profile with ID " + ownerId + " was not found"));
    }

    private ProductResponse toResponse(Product product) {
        SellerProfile owner = product.getOwner();
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(),
                new LinkedHashSet<>(product.getTags()), owner.getId(), owner.getShopName());
    }

    private ProductPageResponse toPageResponse(Page<Product> result) {
        boolean empty = result.getTotalElements() == 0;
        return new ProductPageResponse(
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
}
