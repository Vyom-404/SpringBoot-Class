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
        projects.sort((a, b) -> Long.compare(a.getId(), b.getId()));
        return projects;
    }
    @Override public Project getProjectById(Long id) { return id == null ? null : projectStore.get(id); }
    @Override public Project createProject(Project project) {
        if (project == null) throw new IllegalArgumentException("Project must not be null");
        project.setId(idCounter.getAndIncrement());
        projectStore.put(project.getId(), project);
        return project;
    }
    @Override public Project replaceProject(Long id, Project project) {
        if (id == null || project == null || !projectStore.containsKey(id)) return null;
        project.setId(id);
        projectStore.put(id, project);
        return project;
    }
    @Override public Project updateProject(Long id, Map<String, Object> updates) {
        if (id == null || updates == null) return null;
        return projectStore.computeIfPresent(id, (key, project) -> {
            for (Map.Entry<String, Object> update : updates.entrySet()) {
                Object value = update.getValue();
                switch (update.getKey()) {
                    case "name" -> project.setName(asString(value, "name"));
                    case "description" -> project.setDescription(asString(value, "description"));
                    case "techStack" -> project.setTechStack(asStringList(value));
                    case "githubUrl" -> project.setGithubUrl(asString(value, "githubUrl"));
                    case "liveUrl" -> project.setLiveUrl(asString(value, "liveUrl"));
                    case "id", "createdAt" -> { }
                    default -> throw new IllegalArgumentException("Unknown project field: " + update.getKey());
                }
            }
            return project;
        });
    }
    @Override public boolean deleteProject(Long id) { return id != null && projectStore.remove(id) != null; }
    private String asString(Object value, String field) {
        if (value == null || value instanceof String) return (String) value;
        throw new IllegalArgumentException(field + " must be a string");
    }
    private List<String> asStringList(Object value) {
        if (!(value instanceof List<?> values)) throw new IllegalArgumentException("techStack must be a list of strings");
        List<String> strings = new ArrayList<>();
        for (Object item : values) {
            if (!(item instanceof String)) throw new IllegalArgumentException("techStack must contain only strings");
            strings.add((String) item);
        }
        return strings;
    }
}
