package br.com.inovetrix.labs.encurtadorurl.repository;

import br.com.inovetrix.labs.encurtadorurl.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {

    // Spring Data JPA
    Optional<UrlMapping> findByShortCode(String shortCode);
}
