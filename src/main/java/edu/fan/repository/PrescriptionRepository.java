package edu.fan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Integer>{

	
	
	// now patient can see its all prescription by patientId,bcz Prescription entity has,
	// Patient obj
	public List<Prescription> findByPatientId(int patientId);
	
	
	
	
	
	
}
