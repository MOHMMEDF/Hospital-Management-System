package edu.fan.exception;

import java.time.LocalTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MYGlobalExceptionHandling {

	@ExceptionHandler(PatientNotFound.class)
	public ResponseEntity<ExceptionInfo> handlePatientNotFoundException(PatientNotFound p){
		
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.NOT_FOUND.value());
		info.setMessage(p.getMessage());
		info.setExceptionTime(LocalTime.now());
		return new ResponseEntity<ExceptionInfo> (info,HttpStatus.NOT_FOUND);
	}
	
	// now for Doctor NotFound
	
	@ExceptionHandler(DoctorNotFound.class)
	public ResponseEntity<ExceptionInfo> handleDoctorNotFoundException(DoctorNotFound d){
		
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.NOT_FOUND.value());
		info.setMessage(d.getMessage());
		info.setExceptionTime(LocalTime.now());
		return new ResponseEntity<ExceptionInfo> (info,HttpStatus.NOT_FOUND);
	}
	
	// for Nurse not found Exception 
	

	@ExceptionHandler(NurseNotFound.class)
	public ResponseEntity<ExceptionInfo> handleDoctorNotFoundException(NurseNotFound n){
		
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.NOT_FOUND.value());
		info.setMessage(n.getMessage());
		info.setExceptionTime(LocalTime.now());
		return new ResponseEntity<ExceptionInfo> (info,HttpStatus.NOT_FOUND);
	}
	
	// for Appointment not found
	

	@ExceptionHandler(AppointmentNotFound.class)
	public ResponseEntity<ExceptionInfo> handleDoctorNotFoundException(AppointmentNotFound a){
		
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.NOT_FOUND.value());
		info.setMessage(a.getMessage());
		info.setExceptionTime(LocalTime.now());
		return new ResponseEntity<ExceptionInfo> (info,HttpStatus.NOT_FOUND);
	}
}
