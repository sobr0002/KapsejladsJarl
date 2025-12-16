package com.example.kapsejladsjarl.repository;

import com.example.kapsejladsjarl.model.Boat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoatRepository extends JpaRepository<Boat, Long> {
}
