package com.tecsup.petclinic.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.tecsup.petclinic.entities.Owner;
import java.util.List;

@Repository
public interface OwnerRepository extends CrudRepository<Owner, Long> {

    // Método adicional común en PetClinic para buscar por apellido
    List<Owner> findByLastName(String lastName);
}