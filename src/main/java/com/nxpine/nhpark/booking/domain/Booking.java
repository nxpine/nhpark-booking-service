package com.nxpine.nhpark.booking.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "booking")
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_dt")
    private LocalDateTime startDateTime;

    @Column(name = "end_dt")
    private LocalDateTime endDateTime;

    private String status;

    @Column(name = "created_dt")
    private LocalDateTime createdDateTime;
    
    @Column(name = "customer_id")
    private Long customerId;
    
    @Column(name = "veh_id")
    private Long vehicleId;
}