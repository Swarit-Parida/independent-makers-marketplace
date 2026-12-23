package edu.sst.independentmakersmarketplace.controller;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.service.SellerProfileService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
@Validated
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
    public ResponseEntity<SellerProfilePageResponse> findAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @jakarta.validation.constraints.Max(100) int size) {
        return ResponseEntity.ok(sellerProfileService.findAll(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> findById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(sellerProfileService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> replace(
            @PathVariable @Positive Long id,
            @Valid @RequestBody SellerProfileReplaceRequest request) {
        return ResponseEntity.ok(sellerProfileService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> patch(
            @PathVariable @Positive Long id,
            @Valid @RequestBody SellerProfilePatchRequest request) {
        return ResponseEntity.ok(sellerProfileService.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<SellerProfilePageResponse> searchByTag(
            @RequestParam @NotBlank @Size(min = 1, max = 42) String tag,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @jakarta.validation.constraints.Max(100) int size) {
        return ResponseEntity.ok(sellerProfileService.searchByTag(tag, page, size));
    }
}
