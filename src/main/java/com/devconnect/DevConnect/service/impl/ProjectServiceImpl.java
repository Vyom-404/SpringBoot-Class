package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ConcurrentMap<Long, Project> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>(projectStore.values());
        projects.sort((left, right) -> Long.compare(left.getId(), right.getId()));
        return projects;
    }

    @Override
    public Project getProjectById(Long id) {
        return projectStore.get(id);
    }

    @Override
    public Project createProject(Project project) {
        if (project == null) {
            throw new IllegalArgumentException("Project must not be null");
        }
        project.setId(idCounter.getAndIncrement());
        projectStore.put(project.getId(), project);
        return project;
    }

    @Override
    public Project replaceProject(Long id, Project project) {
        if (id == null || project == null || !projectStore.containsKey(id)) {
            return null;
        }
        project.setId(id);
        projectStore.put(id, project);
        return project;
    }

    @Override
    public Project updateProject(Long id, Map<String, Object> updates) {
        if (id == null || updates == null) {
            return null;
        }
        return projectStore.computeIfPresent(id, (key, project) -> {
            for (Map.Entry<String, Object> update : updates.entrySet()) {
                Object value = update.getValue();
                switch (update.getKey()) {
                    case "name" -> project.setName(asString(value));
                    case "description" -> project.setDescription(asString(value));
                    case "techStack" -> project.setTechStack(asStringList(value));
                    case "githubUrl" -> project.setGithubUrl(asString(value));
                    case "liveUrl" -> project.setLiveUrl(asString(value));
                    // ID and createdAt are server managed.
                    case "id", "createdAt" -> { }
                    default -> throw new IllegalArgumentException("Unknown project field: " + update.getKey());
                }
            }
            return project;
        });
    }

    @Override
    public boolean deleteProject(Long id) {
        return id != null && projectStore.remove(id) != null;
    }

    private String asString(Object value) {
        if (value == null || value instanceof String) {
            return (String) value;
        }
        throw new IllegalArgumentException("Project text fields must be strings");
    }

    private List<String> asStringList(Object value) {
        if (!(value instanceof List<?> values)) {
            throw new IllegalArgumentException("techStack must be a list of strings");
        }
        List<String> strings = new ArrayList<>();
        for (Object item : values) {
            if (!(item instanceof String)) {
                throw new IllegalArgumentException("techStack must contain only strings");
            }
            strings.add((String) item);
        }
        return strings;
    }
}
