package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Developer getDeveloperById(Long id) {
        return id == null ? null : developerRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Developer> getDeveloperBySkill(String skill) {
        return skill == null ? List.of() : developerRepository.findDistinctBySkillsContaining(skill);
    }

    @Override
    public Developer createDeveloper(Developer developer) {
        if (developer == null) throw new IllegalArgumentException("Developer must not be null");
        if (developerRepository.findByEmail(developer.getEmail()).isPresent()) return null;
        if (developerRepository.findByPhoneNumber(developer.getPhoneNumber()).isPresent()) return null;
        developer.setId(null);
        return developerRepository.save(developer);
    }

    @Override
    public Developer replaceDeveloper(Long id, Developer developer) {
        if (id == null || developer == null || !developerRepository.existsById(id)) return null;
        developer.setId(id);
        return developerRepository.save(developer);
    }

    @Override
    public Developer updateDeveloper(Long id, Map<String, Object> updates) {
        if (id == null || updates == null) return null;
        Developer developer = developerRepository.findById(id).orElse(null);
        if (developer == null) return null;
        for (Map.Entry<String, Object> update : updates.entrySet()) {
            String field = update.getKey();
            Object value = update.getValue();
            switch (field) {
                case "name" -> developer.setName(asString(value, field));
                case "email" -> developer.setEmail(asString(value, field));
                case "phoneNumber" -> developer.setPhoneNumber(asString(value, field));
                case "bio" -> developer.setBio(asString(value, field));
                case "city" -> developer.setCity(asString(value, field));
                case "skills" -> developer.setSkills(asStringList(value, field));
                case "linkedInURL" -> developer.setLinkedInURL(asString(value, field));
                case "githubInURL" -> developer.setGithubInURL(asString(value, field));
                case "yearsOfExperience" -> developer.setYearsOfExperience(asDouble(value, field));
                case "id", "createdAt", "updatedAt" -> { }
                default -> throw new IllegalArgumentException("Unknown developer field: " + field);
            }
        }
        return developerRepository.save(developer);
    }

    private String asString(Object value, String field) {
        if (value == null || value instanceof String) return (String) value;
        throw new IllegalArgumentException(field + " must be a string");
    }

    private List<String> asStringList(Object value, String field) {
        if (!(value instanceof List<?> values)) throw new IllegalArgumentException(field + " must be a list of strings");
        return values.stream().map(item -> {
            if (!(item instanceof String)) throw new IllegalArgumentException(field + " must contain only strings");
            return (String) item;
        }).toList();
    }

    private Double asDouble(Object value, String field) {
        if (value == null) return null;
        if (value instanceof Number number) return number.doubleValue();
        throw new IllegalArgumentException(field + " must be a number");
    }
}
