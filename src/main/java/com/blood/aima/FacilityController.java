package com.blood.aima;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facilities")
public class FacilityController {

    private final FacilityRepository facilityRepository;

    public FacilityController(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    @GetMapping
    public List<Facility> getAllFacilities(@RequestParam(required = false) Boolean onlyActive) {
        if (Boolean.TRUE.equals(onlyActive)) {
            return facilityRepository.findByActiveTrue();
        }
        return facilityRepository.findAll();
    }

    @GetMapping("/{id}")
    public Facility getFacilityById(@PathVariable Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Facility createFacility(@RequestBody Facility facility) {
        return facilityRepository.save(facility);
    }
}