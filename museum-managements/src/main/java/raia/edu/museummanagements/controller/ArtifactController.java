package raia.edu.museummanagements.controller;

import raia.edu.museummanagements.entity.Artifact;
import raia.edu.museummanagements.service.ArtifactService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class ArtifactController {

    private final ArtifactService service;

    public ArtifactController(ArtifactService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<Artifact> list = service.getAll(page);
        model.addAttribute("list", list);
        return "index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("artifact", new Artifact());
        return "create";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Artifact artifact,
                       BindingResult result) {

        if (artifact.getDate() != null &&
                artifact.getDate().isAfter(LocalDate.now())) {
            result.rejectValue("date", "error.date", "Không được ngày tương lai");
        }

        if (result.hasErrors()) {
            return artifact.getId() == null ? "create" : "edit";
        }

        service.save(artifact);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("artifact", service.getById(id));
        return "edit";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                         @RequestParam(defaultValue = "0") int page,
                         Model model) {

        model.addAttribute("list", service.search(keyword, page));
        return "index";
    }
}