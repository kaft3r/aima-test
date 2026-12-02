package com.blood.aima;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/donors")
public class DonorController {

    private final DonorRepository repo;

    public DonorController(DonorRepository repo) {
        this.repo = repo;
    }

    // Προσθέτει έναν δοκιμαστικό δότη όταν ανοίξεις το link στον browser
    @GetMapping("/add")
    public Donor addTestDonor(@RequestParam(defaultValue = "Nikos") String name,
                              @RequestParam(defaultValue = "O+") String bloodType) {
        return repo.save(new Donor(name, bloodType));
    }

    // Επιστρέφει όλους τους δότες από τη MySQL
    @GetMapping
    public List<Donor> getAll() {
        return repo.findAll();
    }
}