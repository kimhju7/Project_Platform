package com.example.project.controller;

import com.example.project.model.Project;
import com.example.project.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectRepository repo;

    @PostMapping("/projects/new")
    public Project create(@RequestBody Project p) {
        return repo.save(p);
    }

    @GetMapping
    public List<Project> list() {
        return repo.findAll();
    }

    @GetMapping("/projects/{id}")
    public Project detail(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/projects/{id}")
    public Project update(@PathVariable Long id, @RequestBody Project p) {
        Project origin = repo.findById(id).orElseThrow();
        origin.setTitle(p.getTitle());
        origin.setDescription(p.getDescription());
        origin.setDeadline(p.getDeadline());
        return repo.save(origin);
    }

    @DeleteMapping("/projects/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

