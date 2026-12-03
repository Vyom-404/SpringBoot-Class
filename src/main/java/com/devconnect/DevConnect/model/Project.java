package com.devconnect.DevConnect.model;

<<<<<<< HEAD
=======
import jakarta.persistence.*;

>>>>>>> origin/main
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

<<<<<<< HEAD
public class Project {
    private Long id;
    private String name;
    private String description;
    private List<String> techStack = new ArrayList<>();
    private String githubUrl;
    private String liveUrl;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Project() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<String> techStack) {
        this.techStack = techStack == null ? new ArrayList<>() : new ArrayList<>(techStack);
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getLiveUrl() {
        return liveUrl;
    }

    public void setLiveUrl(String liveUrl) {
        this.liveUrl = liveUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
=======
@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    @Column(name = "project_title",
            nullable = false)
    private String projectTitle;

    @Column(name = "project_description",
            nullable = false)
    private String projectDescription;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_skills",
            joinColumns = @JoinColumn(name = "projectId"))
    private List<String> skills = new ArrayList<>();

    @Column(name = "project_owner_id",
            nullable = false)
    private Long projectOwnerId;

    @Column(name = "created_at")
    private LocalDateTime projectCreatedAt;

    @Column(name = "github_url")
    private String gitHubUrl;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_members")
    private List<Long> memberIds;

    @PrePersist
    protected void onCreate() {
        this.projectCreatedAt = LocalDateTime.now();
    }

    public Project() {}


    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Long getProjectOwnerId() {
        return projectOwnerId;
    }

    public void setProjectOwnerId(Long projectOwnerId) {
        this.projectOwnerId = projectOwnerId;
    }

    public LocalDateTime getProjectCreatedAt() {
        return projectCreatedAt;
    }

    public void setProjectCreatedAt(LocalDateTime projectCreatedAt) {
        this.projectCreatedAt = projectCreatedAt;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public List<Long> getMemberIds() {
        return memberIds;
    }

    public void setMemberIds(List<Long> memberIds) {
        this.memberIds = memberIds;
>>>>>>> origin/main
    }
}
