package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Vet;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class VetServiceTest {

    @Autowired
    private VetService vetService;

    @Test
    public void testCreateVet() {

        Vet vet = new Vet();
        vet.setFirstName("Carlos");
        vet.setLastName("Perez");
        vet.setEmail("carlos@test.com");
        vet.setPhone("999999999");
        vet.setActive(true);

        Vet createdVet = vetService.create(vet);

        assertNotNull(createdVet);
    }

    @Test
    public void testFindVet() {

        Vet vet = vetService.findById(1L);

        assertNotNull(vet);
    }

    @Test
    public void testUpdateVet() {

        Vet vet = vetService.findById(1L);

        if (vet != null) {

            vet.setFirstName("Juan");

            Vet updatedVet = vetService.update(vet);

            assertEquals("Juan", updatedVet.getFirstName());
        }
    }

    @Test
    public void testDeleteVet() {

        vetService.delete(1L);

        Vet vet = vetService.findById(1L);

        assertNull(vet);
    }
}