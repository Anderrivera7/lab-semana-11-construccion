package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Vet;

import java.util.List;

public interface VetService {

    Vet create(Vet vet);

    Vet update(Vet vet);

    Vet findById(Long id);

    void delete(Long id);

    List<Vet> findAll();
}