package raia.edu.museummanagements.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Artifact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @NotBlank(message = "Nguồn gốc không được để trống")
    private String origin;

    @NotNull(message = "Ngày không được để trống")
    private LocalDate date;

    public Artifact() {}

    public Artifact(Long id, String name, String origin, LocalDate date) {
        this.id = id;
        this.name = name;
        this.origin = origin;
        this.date = date;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}