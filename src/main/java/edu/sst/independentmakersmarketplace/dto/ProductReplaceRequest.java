package edu.sst.independentmakersmarketplace.dto;

<<<<<<< HEAD
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record ProductReplaceRequest(
        @NotBlank @Size(max = 160) String name,
        @NotBlank @Size(max = 1500) String description,
        @NotEmpty Set<@NotBlank @Size(max = 80) String> tags,
        @NotNull @Positive Long ownerId
) {}
=======
/**
 * TODO: Implement ProductReplaceRequest as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class ProductReplaceRequest {

}
>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
