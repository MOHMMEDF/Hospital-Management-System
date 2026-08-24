package edu.fan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer>{

	//now doctor can see today's appointment
	
//	public List<Appointment> findByAppointments
	
	// now doctor can see its all appointments (patientName)
	
	
	
}
