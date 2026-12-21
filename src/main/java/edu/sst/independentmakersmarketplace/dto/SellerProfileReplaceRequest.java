package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record SellerProfileReplaceRequest(
        @NotBlank @Size(max = 120) String shopName,
        @NotBlank @Email @Size(max = 180) String email,
        @NotBlank @Size(max = 1000) String description,
        @NotEmpty Set<@NotBlank @Size(max = 80) String> tags
) {}
