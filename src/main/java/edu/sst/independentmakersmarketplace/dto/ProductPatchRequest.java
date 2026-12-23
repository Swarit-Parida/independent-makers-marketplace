package edu.sst.independentmakersmarketplace.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import java.util.Set;

public class ProductPatchRequest {

    @Size(min = 2, max = 102)
    private String name;
    @Size(min = 5, max = 1002)
    private String description;
    @Size(max = 10)
    private Set<@NotBlank @Size(min = 1, max = 42) String> tags;
    @Positive
    private Long ownerId;

    private boolean nameProvided;
    private boolean descriptionProvided;
    private boolean tagsProvided;
    private boolean ownerIdProvided;

    @JsonSetter("name")
    public void setName(String name) {
        this.nameProvided = true;
        this.name = name;
    }
    @JsonSetter("description")
    public void setDescription(String description) {
        this.descriptionProvided = true;
        this.description = description;
    }
    @JsonSetter("tags")
    public void setTags(Set<String> tags) {
        this.tagsProvided = true;
        this.tags = tags;
    }
    @JsonSetter("ownerId")
    public void setOwnerId(Long ownerId) {
        this.ownerIdProvided = true;
        this.ownerId = ownerId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Set<String> getTags() { return tags; }
    public Long getOwnerId() { return ownerId; }
    public boolean isNameProvided() { return nameProvided; }
    public boolean isDescriptionProvided() { return descriptionProvided; }
    public boolean isTagsProvided() { return tagsProvided; }
    public boolean isOwnerIdProvided() { return ownerIdProvided; }
}
