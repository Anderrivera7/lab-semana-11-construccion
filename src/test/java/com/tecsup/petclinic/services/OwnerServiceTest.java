package com.tecsup.petclinic.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import lombok.extern.slf4j.Slf4j;

import com.tecsup.petclinic.entities.Owner;

@SpringBootTest
@Slf4j
public class OwnerServiceTest {

    @Autowired
    private OwnerService ownerService;

    @Test
    public void testCreateOwner() {
        String FIRST_NAME = "Carlos";
        String LAST_NAME = "Perez";
        String ADDRESS = "Av. Cascanueces 123";
        String CITY = "Lima";
        String TELEPHONE = "999999999";

        Owner owner = new Owner();
        owner.setFirstName(FIRST_NAME);
        owner.setLastName(LAST_NAME);
        owner.setAddress(ADDRESS);
        owner.setCity(CITY);
        owner.setTelephone(TELEPHONE);

        Owner ownerCreated = ownerService.create(owner);
        log.info("OWNER CREATED: " + ownerCreated.toString());

        // Validaciones (Assertions)
        assertNotNull(ownerCreated.getId());
        assertEquals(FIRST_NAME, ownerCreated.getFirstName());
        assertEquals(LAST_NAME, ownerCreated.getLastName());
        assertEquals(ADDRESS, ownerCreated.getAddress());
        assertEquals(CITY, ownerCreated.getCity());
        assertEquals(TELEPHONE, ownerCreated.getTelephone());
    }


    @Test
    public void testFindOwnerById() {
        Long ID = 1L;
        String EXPECTED_FIRST_NAME = "George";

        try {
            Owner owner = ownerService.findById(ID);
            log.info("OWNER FOUND: " + owner.toString());

            assertNotNull(owner);
            assertEquals(EXPECTED_FIRST_NAME, owner.getFirstName());
        } catch (Exception e) {
            log.error("Error al buscar el dueño: " + e.getMessage());
            assertTrue(false);
        }
    }

    @Test
    public void testUpdateOwner() {
        String FIRST_NAME = "George";
        String NEW_FIRST_NAME = "George Updated";

        // 1. Preparar el objeto inicial (asumiendo datos base)
        Owner owner = new Owner();
        owner.setFirstName(FIRST_NAME);
        owner.setLastName("Franklin");
        owner.setAddress("110 W. Liberty St.");
        owner.setCity("Madison");
        owner.setTelephone("6085551023");

        Owner ownerCreated = ownerService.create(owner);

        // 2. Modificar el campo deseado
        ownerCreated.setFirstName(NEW_FIRST_NAME);
        Owner ownerUpdated = ownerService.update(ownerCreated);
        log.info("OWNER UPDATED: " + ownerUpdated.toString());

        // 3. Validar los cambios reflejados
        assertEquals(NEW_FIRST_NAME, ownerUpdated.getFirstName());
    }

    @Test
    public void testDeleteOwner() {
        // 1. Crear un registro temporal para asegurar su existencia aislada
        Owner owner = new Owner();
        owner.setFirstName("Juan");
        owner.setLastName("Gomez");
        owner.setAddress("Av. Lima 456");
        owner.setCity("Ate");
        owner.setTelephone("987654321");

        Owner ownerCreated = ownerService.create(owner);
        Long idToDelete = ownerCreated.getId();
        assertNotNull(idToDelete);

        try {
            ownerService.delete(idToDelete);
            log.info("OWNER DELETED WITH ID: " + idToDelete);
        } catch (Exception e) {
            log.error("Error durante la eliminación: " + e.getMessage());
            assertTrue(false);
        }

        try {
            Owner ownerDeleted = ownerService.findById(idToDelete);
            assertNull(ownerDeleted);
        } catch (Exception e) {
            log.info("Confirmado: El registro fue removido satisfactoriamente de la BD.");
            assertTrue(true);
        }
    }
}