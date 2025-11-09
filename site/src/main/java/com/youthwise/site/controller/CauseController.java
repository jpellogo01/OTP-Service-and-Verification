package com.youthwise.site.controller;

import com.youthwise.site.model.Cause;
import com.youthwise.site.repository.CauseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/causes")
@RequiredArgsConstructor
public class CauseController {

    private final CauseRepository causeRepository;

    // Get all causes
    @GetMapping
    public ResponseEntity<List<Cause>> getAllCauses() {
        return ResponseEntity.ok(causeRepository.findAll());
    }

    // Get cause by ID
    @GetMapping("/{id}")
    public ResponseEntity<Cause> getCauseById(@PathVariable Long id) {
        return causeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
