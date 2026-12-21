package edu.sst.independentmakersmarketplace.entity;

<<<<<<< HEAD
import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String name;

    @Column(nullable = false, length = 1500)
    private String description;

    @ElementCollection
    @CollectionTable(name = "product_tags",
            joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "tag", nullable = false, length = 80)
    private Set<String> tags = new LinkedHashSet<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private SellerProfile owner;

    public Product() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) {
        this.tags = tags == null ? new LinkedHashSet<>() : new LinkedHashSet<>(tags);
    }

    public SellerProfile getOwner() { return owner; }
    public void setOwner(SellerProfile owner) { this.owner = owner; }
=======
/**
 * TODO: Implement Product as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class Product {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
