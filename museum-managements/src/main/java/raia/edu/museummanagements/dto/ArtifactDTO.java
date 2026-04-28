package raia.edu.museummanagements.dto;

import java.time.LocalDate;

public record ArtifactDTO(
        Long id,
        String name,
        String origin,
        LocalDate date
) {}