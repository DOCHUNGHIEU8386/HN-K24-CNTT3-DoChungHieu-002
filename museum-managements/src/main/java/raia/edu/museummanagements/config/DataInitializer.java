package raia.edu.museummanagements.config;

import raia.edu.museummanagements.entity.Artifact;
import raia.edu.museummanagements.repository.ArtifactRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer {

    private final ArtifactRepository repo;

    public DataInitializer(ArtifactRepository repo) {
        this.repo = repo;
    }

    @PostConstruct
    public void init() {
        if (repo.count() == 0) {
            for (int i = 1; i <= 10; i++) {
                repo.save(new Artifact(
                        null,
                        "Artifact " + i,
                        "Vietnam " + i,
                        LocalDate.now().minusDays(i)
                ));
            }
        }
    }
}