package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Owner;
import java.util.List;

public interface OwnerService {

    Owner create(Owner owner);

    Owner update(Owner owner);

    void delete(Long id) throws Exception;

    Owner findById(Long id) throws Exception;

    List<Owner> findByLastName(String lastName);
}