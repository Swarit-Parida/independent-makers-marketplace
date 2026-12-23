package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record ProductReplaceRequest(
        @NotBlank @Size(min = 2, max = 102) String name,
        @NotBlank @Size(min = 5, max = 1002) String description,
        @NotNull @Size(max = 10) Set<@NotBlank @Size(min = 1, max = 42) String> tags,
        @NotNull @Positive Long ownerId
) {}
