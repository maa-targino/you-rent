package com.targino.yourent.domain.core.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Vehicle {
    private final UUID id;
    private final String make;
    private final String model;
    private final int year;
    private final String plate;
    private final UUID ownerId;
    private final LocalDateTime createdAt;

    public Vehicle(UUID id, String make, String model, int year, String plate, UUID ownerId, LocalDateTime createdAt) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.plate = plate;
        this.ownerId = ownerId;
        this.createdAt = createdAt;
    }

} 