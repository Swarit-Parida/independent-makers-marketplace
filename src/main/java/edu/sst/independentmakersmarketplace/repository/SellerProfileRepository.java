package edu.sst.independentmakersmarketplace.repository;

<<<<<<< HEAD
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SellerProfileRepository extends JpaRepository<SellerProfile, Long> {

    Optional<SellerProfile> findByEmailIgnoreCase(String email);

    @Query("select distinct s from SellerProfile s join s.tags tag " +
           "where lower(tag) = lower(:tag)")
    List<SellerProfile> findDistinctByTag(@Param("tag") String tag);
=======
/**
 * TODO: Implement SellerProfileRepository as specified in Spring Boot Lab 02.
 * This starter file is intentionally incomplete.
 */
public class SellerProfileRepository {

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
}
