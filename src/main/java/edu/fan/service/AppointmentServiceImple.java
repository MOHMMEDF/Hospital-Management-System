package edu.fan.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.AppointmentReqDto;
import edu.fan.Dto.AppointmentRespDto;
import edu.fan.entities.Appointment;
import edu.fan.entities.Doctor;
import edu.fan.entities.Patient;
import edu.fan.enums.AppointmentStatus;
import edu.fan.exception.DoctorNotFound;
import edu.fan.exception.PatientNotFound;
import edu.fan.repository.AppointmentRepository;
import edu.fan.repository.DoctorRepository;
import edu.fan.repository.PatientRepository;

@Service
public class AppointmentServiceImple implements AppointmentService{

	@Autowired
	AppointmentRepository appointmentRepository;
	
	@Autowired
	DoctorRepository doctorRepository;
	
	@Autowired
	PatientRepository patientRepository;
	
	@Override
	public AppointmentRespDto saveAppointment(AppointmentReqDto appointmentReqDto) {
		// first fetch patient first if he is available or not in our database
		
		Optional<Patient> p=patientRepository.findById(appointmentReqDto.getPatientId());
		if(p.isEmpty()) {
			throw new PatientNotFound("patient not found with given id"+" "+appointmentReqDto.getPatientId());
		}
		Patient existingPatient=p.get();
		// check doctor is present or not 
		Optional<Doctor> d=doctorRepository.findById(appointmentReqDto.getDoctorId());
		if(d.isEmpty()) {
			throw new DoctorNotFound("Doctor not found with given DoctorId"+" "+appointmentReqDto.getDoctorId());
			
		}
		Doctor existingDoctor=d.get();
		// here create object of Appointment
		Appointment a=new Appointment();
		a.setAppointmentdate(appointmentReqDto.getAppointmentDate());
		a.setAppointmenttime(appointmentReqDto.getAppointmentTime());
		a.setPatient(existingPatient);
		a.setDoctor(existingDoctor);
		
//		Doctor existingDoctor=d.get(); // doctor get
		// now check doctor availability by its methods Doctor appointment with time date and status
		
	Optional<Appointment> existingAppointment= appointmentRepository
			.findByDoctorAndAppointmentdateAndAppointmenttimeAndStatus
			(existingDoctor, appointmentReqDto.getAppointmentDate(), 
						appointmentReqDto.getAppointmentTime(), AppointmentStatus.BOOKED);
		
		if(existingAppointment.isPresent()) {
			a.setStatus(AppointmentStatus.PENDING);
		}
		
		else {
			a.setStatus(AppointmentStatus.BOOKED);
		}
		
		// and if doctor is not found i.e doctor is free this slot so patient can book 
		
		// make appointment for this patient
		
//		
//		a.setAppointmentdate(LocalDate.now());
//		a.setAppointmenttime(LocalTime.now());
//		a.setPatient(existingPatient);
//		a.setDoctor(existingDoctor);
//		a.setStatus(AppointmentStatus.BOOKED);
//		
//		
		Appointment savedAppointment=appointmentRepository.save(a);  // saving in to database this appointment 
		
		//now create resp object and map savedAppointment in this
		
		AppointmentRespDto response=new AppointmentRespDto();
		
		response.setAppointmentId(savedAppointment.getId());
		response.setAppointmentDate(savedAppointment.getAppointmentdate());
		response.setAppointmentTime(savedAppointment.getAppointmenttime());
		response.setPatientName(savedAppointment.getPatient().getName());
		response.setDoctorName(savedAppointment.getDoctor().getName());
		response.setStatus(savedAppointment.getStatus());
		
		return response;
		
	}
	
	
	
	
	
	//
	

	
}
