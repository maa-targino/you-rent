package com.targino.yourent.domain.core.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Renter {
    private final UUID id;
    private final String email;
    private final String passwdHash;
    private final String firstName;
    private final String lastName;
    private final LocalDateTime birthDate;
    private final int age;
    private final LocalDateTime registeredAt;


    public Renter(UUID id, String email, String passwdHash, String firstName, String lastName, LocalDateTime birthDate, int age, LocalDateTime registeredAt) {
        this.id = id;
        this.email = email;
        this.passwdHash = passwdHash;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.age = age;
        this.registeredAt = registeredAt;

    }

} 