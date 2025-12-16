package com.example.kapsejladsjarl.model;

import lombok.Getter;

@Getter
public enum BoatType {

    LONGER_THAN_40_FEET("Longer than 40 feet"),
    LESS_THAN_25_FEET("Less than 25 feet"),
    BETWEEN_25_AND_40_FEET("Between 25 and 40 feet");

    private final String displayName;

    BoatType(String displayName) {
        this.displayName = displayName;
    }

}
