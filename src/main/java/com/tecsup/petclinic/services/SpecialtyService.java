package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import java.util.List;

public interface SpecialtyService {
    Specialty create(Specialty specialty);
    Specialty update(Specialty specialty);
    Specialty findById(Long id);
    void delete(Long id);
    List<Specialty> findAll();
}