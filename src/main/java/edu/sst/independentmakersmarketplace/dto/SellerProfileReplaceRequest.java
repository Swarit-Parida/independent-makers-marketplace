package edu.sst.independentmakersmarketplace.dto;

<<<<<<< HEAD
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
=======
/**
 * TODO: Implement SellerProfileReplaceRequest as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class SellerProfileReplaceRequest {

}
>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
