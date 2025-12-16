package com.example.kapsejladsjarl.controller;

import com.example.kapsejladsjarl.model.Boat;
import com.example.kapsejladsjarl.repository.BoatRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/boats")
public class BoatRestController {

    private BoatRepository boatRepository;

    public BoatRestController(BoatRepository boatRepository) {
        this.boatRepository = boatRepository;
    }

    @GetMapping
    public ResponseEntity<List<Boat>> getAllBoats() {

        List<Boat> boats = boatRepository.findAll();
        return ResponseEntity.ok(boats);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Boat> getBoatById(@PathVariable Long id) {

        Boat boat = boatRepository.findById(id).orElse(null);

        if (boat != null) {
            return ResponseEntity.ok(boat);

        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
