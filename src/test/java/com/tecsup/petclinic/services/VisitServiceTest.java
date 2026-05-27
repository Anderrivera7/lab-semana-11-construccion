package com.tecsup.petclinic.services;

import static org.junit.jupiter.api.Assertions.*;

import com.tecsup.petclinic.entities.Visit;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Date;
import java.util.List;

@SpringBootTest
@Slf4j
public class VisitServiceTest {

    @Autowired
    private VisitService visitService;

    @Test
    public void testFindVisitById() {
        Long ID = 1L;

        Visit visit = visitService.findById(ID);

        assertNotNull(visit);
        assertEquals(ID, visit.getId());
        log.info("Visit encontrada: " + visit);
    }

    @Test
    public void testCreateVisit() {
        Long PET_ID = 1L;
        Long VET_ID = 1L;
        String DESCRIPTION = "annual checkup";
        Double COST = 80.00;

        Visit visit = new Visit();
        visit.setPetId(PET_ID);
        visit.setVetId(VET_ID);
        visit.setVisitDate(new Date());
        visit.setDescription(DESCRIPTION);
        visit.setCost(COST);

        Visit created = visitService.create(visit);
        log.info("Visit creada: " + created);

        assertNotNull(created.getId());
        assertEquals(DESCRIPTION, created.getDescription());
        assertEquals(COST, created.getCost());
    }

    @Test
    public void testUpdateVisit() {
        Visit visit = new Visit();
        visit.setPetId(2L);
        visit.setVetId(2L);
        visit.setVisitDate(new Date());
        visit.setDescription("routine exam");
        visit.setCost(50.00);

        Visit created = visitService.create(visit);
        log.info("Antes del update: " + created);

        created.setDescription("routine exam updated");
        created.setCost(75.00);
        Visit updated = visitService.update(created);
        log.info("Despues del update: " + updated);

        assertEquals("routine exam updated", updated.getDescription());
        assertEquals(75.00, updated.getCost());
    }

    @Test
    public void testDeleteVisit() {
        Visit visit = new Visit();
        visit.setPetId(3L);
        visit.setVetId(1L);
        visit.setVisitDate(new Date());
        visit.setDescription("vaccination");
        visit.setCost(45.00);

        Visit created = visitService.create(visit);
        Long ID = created.getId();
        log.info("Visit a eliminar: " + created);

        visitService.delete(ID);

        Visit deleted = visitService.findById(ID);
        assertNull(deleted);
        log.info("Visit eliminada correctamente");
    }

    @Test
    public void testFindAllVisits() {
        List<Visit> visits = visitService.findAll();
        log.info("Total visits: " + visits.size());
        assertTrue(visits.size() > 0);
    }
}