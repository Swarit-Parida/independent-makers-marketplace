package edu.sst.independentmakersmarketplace.repository;

<<<<<<< HEAD
import edu.sst.independentmakersmarketplace.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select distinct p from Product p join p.tags tag " +
           "where lower(tag) = lower(:tag)")
    List<Product> findDistinctByTag(@Param("tag") String tag);

    List<Product> findByOwner_Id(Long ownerId);
=======
/**
 * TODO: Implement ProductRepository as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class ProductRepository {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
