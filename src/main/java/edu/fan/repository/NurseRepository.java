package edu.fan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Nurse;

public interface NurseRepository extends JpaRepository<Nurse, Integer>{

}
