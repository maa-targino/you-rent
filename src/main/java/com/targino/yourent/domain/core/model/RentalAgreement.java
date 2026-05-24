package com.targino.yourent.domain.core.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class RentalAgreement {
    private final UUID id;
    private final Vehicle vehicle;
    private final Renter renter;
    private final LocalDateTime agreementDate;
    private final LocalDateTime pickUpDate;
    private final LocalDateTime dropOffDate;
    private final Long rate;
    private final Long amount;

    public RentalAgreement(UUID id, Vehicle vehicle, Renter renter, LocalDateTime agreementDate, LocalDateTime pickUpDate, LocalDateTime dropOffDate, Long rate, Long amount) {
        this.id = id;
        this.vehicle = vehicle;
        this.renter = renter;
        this.agreementDate = agreementDate;
        this.pickUpDate = pickUpDate;
        this.dropOffDate = dropOffDate;
        this.rate = rate;
        this.amount = amount;
    }

} 