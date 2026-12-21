package edu.sst.independentmakersmarketplace.controller;

<<<<<<< HEAD
import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.service.SellerProfileService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class SellerProfileController {

    private final SellerProfileService sellerProfileService;

    public SellerProfileController(SellerProfileService sellerProfileService) {
        this.sellerProfileService = sellerProfileService;
    }

    @PostMapping
    public ResponseEntity<SellerProfileResponse> create(
            @Valid @RequestBody SellerProfileCreateRequest request) {
        SellerProfileResponse response = sellerProfileService.create(request);
        return ResponseEntity.created(URI.create("/api/profiles/" + response.id())).body(response);
    }

    @GetMapping
    public ResponseEntity<List<SellerProfileResponse>> findAll() {
        return ResponseEntity.ok(sellerProfileService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(sellerProfileService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> replace(
            @PathVariable Long id,
            @Valid @RequestBody SellerProfileReplaceRequest request) {
        return ResponseEntity.ok(sellerProfileService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> patch(
            @PathVariable Long id,
            @RequestBody SellerProfilePatchRequest request) {
        return ResponseEntity.ok(sellerProfileService.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<SellerProfileResponse>> searchByTag(@RequestParam String tag) {
        return ResponseEntity.ok(sellerProfileService.searchByTag(tag));
    }
=======
/**
 * TODO: Implement SellerProfileController as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class SellerProfileController {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
