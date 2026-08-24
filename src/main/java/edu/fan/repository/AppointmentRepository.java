package edu.fan.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Appointment;
import edu.fan.entities.Doctor;
import edu.fan.enums.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer>{

	// create method to check doctor is present for this date and time or not
	
	
	public Optional<Appointment> 
			findByDoctorAndAppointmentdateAndAppointmenttimeAndStatus
		(Doctor doctor,LocalDate appointmentDate,LocalTime appointmentTime,AppointmentStatus status);
	
	
	// now patient can see its all appointment by patient id,as Patient obj is present
	// in Appointment entity
	
	public List<Appointment> findByPatientId(int patientId);
	
	
	
	// now patient can see its Booked appointment ,also using this method it will check pending appointment
	// completed appointment
	public List<Appointment> findByPatientIdAndStatus(int patientId,AppointmentStatus appointmentStatus);
	
	
	
	// now admin or doctor can check today's appointment with today's date
	
	public List<Appointment> findByAppointmentdate(LocalDate date);
	
	//now doctor can see its all appointment By doctorId
	
	public List<Appointment> findByDoctorId(int doctorId);
	
}
