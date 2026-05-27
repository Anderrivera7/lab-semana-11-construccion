package com.tecsup.petclinic.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Table(name = "visits")
@Data
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "vet_id")
    private Long vetId;

    @Column(name = "visit_date")
    private Date visitDate;

    private String description;
    private Double cost;
}