package edu.sst.independentmakersmarketplace.service;

<<<<<<< HEAD
import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.Product;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.repository.ProductRepository;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import java.util.LinkedHashSet;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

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
        SellerProfile owner = getOwner(request.ownerId());
        Product product = new Product();
        product.setName(request.name().trim());
        product.setDescription(request.description().trim());
        product.setTags(cleanTags(request.tags()));
        product.setOwner(owner);
        return toResponse(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return toResponse(getProduct(id));
    }

    public ProductResponse replace(Long id, ProductReplaceRequest request) {
        Product product = getProduct(id);
        SellerProfile owner = getOwner(request.ownerId());
        product.setName(request.name().trim());
        product.setDescription(request.description().trim());
        product.setTags(cleanTags(request.tags()));
        product.setOwner(owner);
        return toResponse(productRepository.save(product));
    }

    public ProductResponse patch(Long id, ProductPatchRequest request) {
        Product product = getProduct(id);

        if (request.name() != null) {
            requireText(request.name(), "name");
            product.setName(request.name().trim());
        }
        if (request.description() != null) {
            requireText(request.description(), "description");
            product.setDescription(request.description().trim());
        }
        if (request.tags() != null) {
            if (request.tags().isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tags cannot be empty");
            }
            product.setTags(cleanTags(request.tags()));
        }
        if (request.ownerId() != null) {
            product.setOwner(getOwner(request.ownerId()));
        }
        return toResponse(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> searchByTag(String tag) {
        if (!StringUtils.hasText(tag)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tag is required");
        }
        return productRepository.findDistinctByTag(tag.trim())
                .stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByOwnerId(Long ownerId) {
        getOwner(ownerId);
        return productRepository.findByOwner_Id(ownerId).stream().map(this::toResponse).toList();
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    private SellerProfile getOwner(Long ownerId) {
        return sellerProfileRepository.findById(ownerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller profile not found"));
    }

    private ProductResponse toResponse(Product product) {
        SellerProfile owner = product.getOwner();
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(),
                new LinkedHashSet<>(product.getTags()), owner.getId(), owner.getShopName());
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
=======
/**
 * TODO: Implement ProductService as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class ProductService {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
