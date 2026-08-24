package edu.fan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer>{

	
}
