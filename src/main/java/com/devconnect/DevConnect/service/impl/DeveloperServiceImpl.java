package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developerStore.values());
    }

    @Override
    public Developer getDeveloperById(Long id) {
        return developerStore.get(id);
    }

    @Override
    public List<Developer> getDeveloperBySkill(String skill) {
        List<Developer> developerWithSkill = new ArrayList<>();

        for(Developer developer : developerStore.values()) {
            if (developer.getSkills() != null && developer.getSkills().contains(skill)) {
                developerWithSkill.add(developer);
            }
        }

        return developerWithSkill;
    }

    @Override
    public Developer createDeveloper(Developer developer) {
        // Check if the email or phoneNumber already exists
        for(Developer existingDeveloper : developerStore.values()) {
            if(existingDeveloper.getPhoneNumber().equals(developer.getPhoneNumber()) ||
            existingDeveloper.getEmail().equals(developer.getEmail())) {
                return developer;
            }
        }

        //Assign ID
        developer.setId(idCounter.getAndIncrement());

        // Assign Sj=kills
        if(developer.getId() > 3) {
            developer.addSkill("React");
            developer.addSkill("JS");
            developer.addSkill("Numpy");
        }
        developer.addSkill("Python");
        developer.addSkill("C++");
        developer.addSkill("TensorFlow");

        // Add the developer to the Store
        developerStore.put(developer.getId(), developer);

        return developer;
    }

    @Override
    public Developer replaceDeveloper(Long id, Developer developer) {
        if(!developerStore.containsKey(id)) {
            return null;
        }
        developer.setId(id);
        developerStore.put(id, developer);

        return developer;
    }

    @Override
    public Developer updateDeveloper(Long id, Map<String, Object> updates) {
        if (id == null || updates == null) {
            return null;
        }
        return developerStore.computeIfPresent(id, (key, developer) -> {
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
                    case "id", "createdAt" -> { }
                    default -> throw new IllegalArgumentException("Unknown developer field: " + field);
                }
            }
            return developer;
        });
    }

    public Developer updateDeveloperName(Long id, String name) {
        return updateDeveloper(id, java.util.Collections.singletonMap("name", name));
    }

    public Developer updateDeveloperEmail(Long id, String email) {
        return updateDeveloper(id, java.util.Collections.singletonMap("email", email));
    }

    private String asString(Object value, String field) {
        if (value == null || value instanceof String) {
            return (String) value;
        }
        throw new IllegalArgumentException(field + " must be a string");
    }

    private List<String> asStringList(Object value, String field) {
        if (!(value instanceof List<?> values)) {
            throw new IllegalArgumentException(field + " must be a list of strings");
        }
        List<String> strings = new ArrayList<>();
        for (Object item : values) {
            if (!(item instanceof String)) {
                throw new IllegalArgumentException(field + " must contain only strings");
            }
            strings.add((String) item);
        }
        return strings;
    }

    private Double asDouble(Object value, String field) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        throw new IllegalArgumentException(field + " must be a number");
    }

}
