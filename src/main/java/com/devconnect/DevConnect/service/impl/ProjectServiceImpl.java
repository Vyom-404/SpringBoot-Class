package com.devconnect.DevConnect.service.impl;

<<<<<<< HEAD
=======
import com.devconnect.DevConnect.model.Developer;
>>>>>>> origin/main
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

<<<<<<< HEAD
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
=======
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
>>>>>>> origin/main
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectServiceImpl implements ProjectService {
<<<<<<< HEAD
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
=======

    // In Memory Storage
    // ConcurrentHashMap - Thread safe hashmap - safe for concurrent requests.
    private final Map<Long, Developer> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);


    @Override
    public List<Project> getAllProjects() {
        return List.of();
    }

    @Override
    public Project getProjectById(Long projectId) {
        return null;
    }

    @Override
    public List<Project> getProjectBySkill(String skill) {
        return List.of();
    }

    @Override
    public List<Project> getProjectByDeveloperId(Long developerId) {
        return List.of();
>>>>>>> origin/main
    }

    @Override
    public Project createProject(Project project) {
<<<<<<< HEAD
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
=======
        return null;
    }

    @Override
    public Project replaceProject(Long projectId, Project project) {
        return null;
    }

    @Override
    public Project updateProject(Long projectId, Map<String, Object> updatedValues) {
        return null;
>>>>>>> origin/main
    }
}
