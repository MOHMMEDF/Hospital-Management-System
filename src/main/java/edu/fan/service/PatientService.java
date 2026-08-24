package edu.fan.service;

import java.util.List;

import edu.fan.Dto.AppointmentRespDto;
import edu.fan.Dto.PatientReqDto;
import edu.fan.Dto.PatientRespDto;
import edu.fan.Dto.PaymentReqDto;
import edu.fan.Dto.PaymentRespDto;
import edu.fan.Dto.PrescriptionRespDto;
import edu.fan.Dto.ReciptRespDto;

public interface PatientService {

	// to save patient
	public abstract PatientRespDto savePatient(PatientReqDto patientReqDto);
	
	// patient can see its all appointment 
	public abstract List<AppointmentRespDto> getMyAppointments(int patientId);
	
	// patient can see its COMPLETED appointments
	
	public abstract List<AppointmentRespDto> getAppointmentByPatientIdAndAppointmentStatus(int patientId);
	
	// patient can see all prescription by PatientId
	public abstract List<PrescriptionRespDto> getMyAllPrescriptionById(int patientId);
	
	// now patient can check its payment by PatientId
	public PaymentRespDto paymentProcess(int appointmentId,PaymentReqDto paymentReqDto);
	
	//now patient can see its all payment history
	
	public abstract List<PaymentRespDto> getMyallPaymentHistory(int patientId);
	
	//now patient can see its recipt by paymentId
	public abstract ReciptRespDto getMyrecipt(int paymentId);
}
