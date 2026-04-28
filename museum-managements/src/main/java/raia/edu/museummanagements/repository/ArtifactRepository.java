package raia.edu.museummanagements.repository;

import raia.edu.museummanagements.entity.Artifact;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;

public interface ArtifactRepository extends JpaRepository<Artifact, Long> {

    @Query("""
        SELECT a FROM Artifact a
        WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(a.origin) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<Artifact> search(String keyword, Pageable pageable);
}