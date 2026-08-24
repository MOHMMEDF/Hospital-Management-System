package edu.fan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Integer>{

	
}
