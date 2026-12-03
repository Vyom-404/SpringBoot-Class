package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Project;
<<<<<<< HEAD
=======
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
>>>>>>> origin/main

import java.util.List;
import java.util.Map;

public interface ProjectService {
<<<<<<< HEAD
    List<Project> getAllProjects();

    Project getProjectById(Long id);

    Project createProject(Project project);

    Project replaceProject(Long id, Project project);

    Project updateProject(Long id, Map<String, Object> updates);

    boolean deleteProject(Long id);
=======

    public List<Project> getAllProjects();

    public Project getProjectById(Long projectId);

    public List<Project> getProjectBySkill(String skill);

    public List<Project> getProjectByDeveloperId(Long developerId);

    public Project createProject(Project project);

    public Project replaceProject(Long projectId, Project project);

    public Project updateProject(Long projectId, Map<String, Object> updatedValues);
>>>>>>> origin/main
}
