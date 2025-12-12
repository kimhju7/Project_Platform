package com.example.project.service;

import com.example.project.model.Project;
import com.example.project.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository repo;

    public Project create(Project p) {
        return repo.save(p);
    }

    public List<Project> list() {
        return repo.findAll();
    }

    public Project detail(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Project update(Long id, Project req) {
        Project p = detail(id);
        p.setTitle(req.getTitle());
        p.setDescription(req.getDescription());
        p.setDeadline(req.getDeadline());
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
