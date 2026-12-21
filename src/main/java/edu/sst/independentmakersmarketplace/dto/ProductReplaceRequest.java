package edu.sst.independentmakersmarketplace.dto;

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
