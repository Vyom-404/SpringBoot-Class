package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }


    @GetMapping
    public List<Developer> getAllDevelopers() {

        return developerService.getAllDevelopers();
    }

    // Path Variable
    @GetMapping("/{id}")
    public ResponseEntity<Developer> getDeveloperByID(@PathVariable Long id) {
        Developer developer = developerService.getDeveloperById(id);
        return developer == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(developer);
    }

    @GetMapping("/search")
    public List<Developer> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name
    ) {

        List<Developer> developers = developerService.getDeveloperBySkill(skill);
        if (name != null && !name.isBlank()) {
            developers = developers.stream()
                    .filter(developer -> developer.getName() != null && developer.getName().contains(name))
                    .toList();
        }
        return developers;
    }

    @PostMapping
    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
        if (developer == null) {
            return ResponseEntity.badRequest().build();
        }
        Developer created = developerService.createDeveloper(developer);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        if (developer == null) {
            return ResponseEntity.badRequest().build();
        }
        Developer updated = developerService.replaceDeveloper(id, developer);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable Long id,
                                                     @RequestBody Map<String, Object> updates) {
        if (updates == null) {
            return ResponseEntity.badRequest().build();
        }
        Developer updated = developerService.updateDeveloper(id, updates);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

}
