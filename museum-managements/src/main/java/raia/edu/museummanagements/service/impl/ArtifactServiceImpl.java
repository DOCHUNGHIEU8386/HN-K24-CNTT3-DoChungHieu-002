package raia.edu.museummanagements.service.impl;

import raia.edu.museummanagements.entity.Artifact;
import raia.edu.museummanagements.repository.ArtifactRepository;
import raia.edu.museummanagements.service.ArtifactService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ArtifactServiceImpl implements ArtifactService {

    private final ArtifactRepository repo;

    public ArtifactServiceImpl(ArtifactRepository repo) {
        this.repo = repo;
    }

    @Override
    public Page<Artifact> getAll(int page) {
        return repo.findAll(PageRequest.of(page, 5));
    }

    @Override
    public Artifact save(Artifact artifact) {
        return repo.save(artifact);
    }

    @Override
    public Artifact getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<Artifact> search(String keyword, int page) {
        return repo.search(keyword, PageRequest.of(page, 5));
    }
}