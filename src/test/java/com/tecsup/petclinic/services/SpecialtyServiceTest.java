package com.tecsup.petclinic.services;

import static org.junit.jupiter.api.Assertions.*;

import com.tecsup.petclinic.entities.Specialty;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
@Slf4j
public class SpecialtyServiceTest {

	@Autowired
	private SpecialtyService specialtyService;

	@Test
	public void testFindSpecialtyById() {
		Long ID = 1L;
		String NAME_EXPECTED = "radiology";

		Specialty specialty = specialtyService.findById(ID);

		assertNotNull(specialty);
		assertEquals(NAME_EXPECTED, specialty.getName());
		log.info("Specialty encontrada: " + specialty);
	}

	@Test
	public void testCreateSpecialty() {
		String NAME = "cardiology";
		String OFFICE = "Room 5";
		Integer H_OPEN = 8;
		Integer H_CLOSE = 17;

		Specialty specialty = new Specialty();
		specialty.setName(NAME);
		specialty.setOffice(OFFICE);
		specialty.setHOpen(H_OPEN);
		specialty.setHClose(H_CLOSE);

		Specialty created = specialtyService.create(specialty);
		log.info("Specialty creada: " + created);

		assertNotNull(created.getId());
		assertEquals(NAME, created.getName());
		assertEquals(OFFICE, created.getOffice());
	}

	@Test
	public void testUpdateSpecialty() {
		Specialty specialty = new Specialty();
		specialty.setName("neurology");
		specialty.setOffice("Room A");
		specialty.setHOpen(9);
		specialty.setHClose(18);

		Specialty created = specialtyService.create(specialty);
		log.info("Antes del update: " + created);

		created.setName("neurology_updated");
		created.setOffice("Room B");
		Specialty updated = specialtyService.update(created);
		log.info("Despues del update: " + updated);

		assertEquals("neurology_updated", updated.getName());
		assertEquals("Room B", updated.getOffice());
	}

	@Test
	public void testDeleteSpecialty() {
		Specialty specialty = new Specialty();
		specialty.setName("ophthalmology");
		specialty.setOffice("Room 3");
		specialty.setHOpen(8);
		specialty.setHClose(16);

		Specialty created = specialtyService.create(specialty);
		Long ID = created.getId();
		log.info("Specialty a eliminar: " + created);

		specialtyService.delete(ID);

		Specialty deleted = specialtyService.findById(ID);
		assertNull(deleted);
		log.info("Specialty eliminada correctamente, findById retorna null");
	}

	@Test
	public void testFindAllSpecialties() {
		List<Specialty> specialties = specialtyService.findAll();
		log.info("Total especialidades: " + specialties.size());
		assertTrue(specialties.size() > 0);
	}
}