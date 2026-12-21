package edu.sst.independentmakersmarketplace.entity;

<<<<<<< HEAD
import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "seller_profiles")
public class SellerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String shopName;

    @Column(nullable = false, unique = true, length = 180)
    private String email;

    @Column(nullable = false, length = 1000)
    private String description;

    @ElementCollection
    @CollectionTable(name = "seller_profile_tags",
            joinColumns = @JoinColumn(name = "seller_profile_id"))
    @Column(name = "tag", nullable = false, length = 80)
    private Set<String> tags = new LinkedHashSet<>();

    @OneToMany(mappedBy = "owner")
    private Set<Product> products = new LinkedHashSet<>();

    public SellerProfile() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) {
        this.tags = tags == null ? new LinkedHashSet<>() : new LinkedHashSet<>(tags);
    }

    public Set<Product> getProducts() { return products; }
    public void setProducts(Set<Product> products) { this.products = products; }
=======
/**
 * TODO: Implement SellerProfile as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class SellerProfile {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
