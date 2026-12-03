package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
<<<<<<< HEAD
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.Map;

import java.util.List;
=======
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
>>>>>>> origin/main

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
<<<<<<< HEAD
=======

>>>>>>> origin/main
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
<<<<<<< HEAD
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        return project == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(project);
=======
    public ResponseEntity<List<Project>> getAllProjects() {

        List<Project> projects = projectService.getAllProjects();
        if(projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(projects);


    }

    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long projectId) {
        Project project = projectService.getProjectById(projectId);

        if (project == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(project);

    }

    @GetMapping("/search")
    public ResponseEntity<List<Project>> getProjectBySkill(@RequestParam String skill) {
        List<Project> projects = projectService.getProjectBySkill(skill);

        if(projects == null || projects.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<Project>> getProjectByDeveloperId(@PathVariable Long developerId) {
        List<Project> projects = projectService.getProjectByDeveloperId(developerId);

        if(projects == null || projects.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(projects);
>>>>>>> origin/main
    }

    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
<<<<<<< HEAD
        if (project == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(project));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> replaceProject(@PathVariable Long id, @RequestBody Project project) {
        if (project == null) {
            return ResponseEntity.badRequest().build();
        }
        Project updated = projectService.replaceProject(id, project);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id,
                                                 @RequestBody Map<String, Object> updates) {
        if (updates == null) {
            return ResponseEntity.badRequest().build();
        }
        Project updated = projectService.updateProject(id, updates);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        return projectService.deleteProject(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
=======
        Project newProject = projectService.createProject(project);
        if(newProject == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);

    }

    @PutMapping("/{projectId}")
    public ResponseEntity<Project> replaceProject(@PathVariable Long projectId,
                                                  @RequestBody Project project) {
        Project newProject = projectService.replaceProject(projectId, project);
        if(newProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(newProject);
    }

    @PatchMapping("/{projectId}")
    public ResponseEntity<Project> updateProject(@PathVariable Long projectId,
                                                 @RequestBody Map<String, Object> updatedValues) {
        Project newProject = projectService.updateProject(projectId, updatedValues);
        if(newProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(newProject);

    }



>>>>>>> origin/main
}
