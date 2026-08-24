package edu.fan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.PatientVitals;

public interface PatientVitalsRepository extends JpaRepository<PatientVitals, Integer>{

}
