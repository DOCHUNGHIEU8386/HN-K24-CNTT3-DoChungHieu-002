package raia.edu.museummanagements.service;

import raia.edu.museummanagements.entity.Artifact;
import org.springframework.data.domain.*;

public interface ArtifactService {
    Page<Artifact> getAll(int page);
    Artifact save(Artifact artifact);
    Artifact getById(Long id);
    void delete(Long id);
    Page<Artifact> search(String keyword, int page);
}