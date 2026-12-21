package edu.sst.independentmakersmarketplace.controller;

<<<<<<< HEAD
import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.service.ProductService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/listings")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductCreateRequest request) {
        ProductResponse response = productService.create(request);
        return ResponseEntity.created(URI.create("/api/listings/" + response.id())).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> replace(
            @PathVariable Long id,
            @Valid @RequestBody ProductReplaceRequest request) {
        return ResponseEntity.ok(productService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse> patch(
            @PathVariable Long id,
            @RequestBody ProductPatchRequest request) {
        return ResponseEntity.ok(productService.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchByTag(@RequestParam String tag) {
        return ResponseEntity.ok(productService.searchByTag(tag));
    }

    @GetMapping("/by-owner/{ownerId}")
    public ResponseEntity<List<ProductResponse>> findByOwnerId(@PathVariable Long ownerId) {
        return ResponseEntity.ok(productService.findByOwnerId(ownerId));
    }
=======
/**
 * TODO: Implement ProductController as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class ProductController {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
