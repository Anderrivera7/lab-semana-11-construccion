package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Visit;
import java.util.List;

public interface VisitService {
    Visit create(Visit visit);
    Visit update(Visit visit);
    Visit findById(Long id);
    void delete(Long id);
    List<Visit> findAll();
}