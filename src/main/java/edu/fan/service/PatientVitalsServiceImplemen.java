package edu.fan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.PatientVitalsReqDto;
import edu.fan.Dto.PatientVitalsRespDto;
import edu.fan.entities.Appointment;
import edu.fan.entities.Nurse;
import edu.fan.entities.Patient;
import edu.fan.entities.PatientVitals;
import edu.fan.exception.AppointmentNotFound;
import edu.fan.exception.NurseNotFound;
import edu.fan.exception.PatientNotFound;
import edu.fan.repository.AppointmentRepository;
import edu.fan.repository.NurseRepository;
import edu.fan.repository.PatientRepository;
import edu.fan.repository.PatientVitalsRepository;

@Service
public class PatientVitalsServiceImplemen implements PatientVitalsService{

	@Autowired
	AppointmentRepository appointmentRepository;
	
	@Autowired
	PatientRepository patientRepository;
	
	@Autowired
	NurseRepository nurseRepository;
	
	@Autowired
	PatientVitalsRepository patientVitalsRepository;
	
	@Override
	public PatientVitalsRespDto savePatientVitals(PatientVitalsReqDto Dto) {
		
		// 1st check nurse is available or not
		
		Nurse existingNurse=nurseRepository.findById(Dto.getNurseId())
				.orElseThrow( ()->new NurseNotFound("Nurse not found with give nurseId"+" "+Dto.getNurseId() ) );
		
		 //find patient with its id
		Patient existingPatient= patientRepository.findById(Dto.getPatientId())
			.orElseThrow(  ()->new PatientNotFound("Patient not found with given id"+" "+Dto.getPatientId() )   );
		
		// now check appointment is available or not 
		Appointment existingAppointment=appointmentRepository.findById(Dto.getAppointmentId())
				.orElseThrow( ()->new AppointmentNotFound("Appointment not found wth given AppointmentId"+" "+Dto.getAppointmentId()) );
		 
		// now if available all then make Patientvitals
		
		PatientVitals pv=new PatientVitals();
		
		pv.setBp(Dto.getBp());
		pv.setWeight(Dto.getWeight());
		pv.setSugar(Dto.getSugar());
		pv.setPatient(existingPatient);
		pv.setNurse(existingNurse);
		pv.setAppointment(existingAppointment);
		
		PatientVitals savedVitals=patientVitalsRepository.save(pv);
		
		
		//now to give response
		
		PatientVitalsRespDto response=new PatientVitalsRespDto();
		
		if(existingAppointment !=null) {
			response.setAppointmentId(savedVitals.getAppointment().getId());
		}
		if(existingPatient !=null) {
			response.setPatientId(savedVitals.getPatient().getId());
		}
		if(existingNurse !=null ) {
			response.setNurseId(savedVitals.getNurse().getId());
		}
		
		response.setBp(savedVitals.getBp());
		response.setSugar(savedVitals.getSugar());
		response.setWeight(savedVitals.getWeight());
		return response;
	}

	
}
