package edu.sst.independentmakersmarketplace.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import java.util.Set;

public class SellerProfilePatchRequest {

    @Size(min = 2, max = 102)
    private String shopName;
    @Email
    @Size(max = 256)
    private String email;
    @Size(min = 5, max = 1002)
    private String description;
    @Size(max = 10)
    private Set<@NotBlank @Size(min = 1, max = 42) String> tags;

    private boolean shopNameProvided;
    private boolean emailProvided;
    private boolean descriptionProvided;
    private boolean tagsProvided;

    @JsonSetter("shopName")
    public void setShopName(String shopName) {
        this.shopNameProvided = true;
        this.shopName = shopName;
    }
    @JsonSetter("email")
    public void setEmail(String email) {
        this.emailProvided = true;
        this.email = email;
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

    public String getShopName() { return shopName; }
    public String getEmail() { return email; }
    public String getDescription() { return description; }
    public Set<String> getTags() { return tags; }
    public boolean isShopNameProvided() { return shopNameProvided; }
    public boolean isEmailProvided() { return emailProvided; }
    public boolean isDescriptionProvided() { return descriptionProvided; }
    public boolean isTagsProvided() { return tagsProvided; }
}
