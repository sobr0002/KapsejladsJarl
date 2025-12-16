package com.example.kapsejladsjarl.config;

import com.example.kapsejladsjarl.model.Boat;
import com.example.kapsejladsjarl.model.BoatType;
import com.example.kapsejladsjarl.repository.BoatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InitData implements CommandLineRunner {

    private final BoatRepository boatRepository;

    public InitData(BoatRepository boatRepository) {
        this.boatRepository = boatRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Boat sailboat = new Boat();
        sailboat.setName("Sailor's Delight");
        sailboat.setBoatType(BoatType.LESS_THAN_25_FEET);
        boatRepository.save(sailboat);


    }
}
