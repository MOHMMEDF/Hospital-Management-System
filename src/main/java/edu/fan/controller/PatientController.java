package edu.fan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.fan.Dto.AppointmentReqDto;
import edu.fan.Dto.AppointmentRespDto;
import edu.fan.Dto.PatientReqDto;
import edu.fan.Dto.PatientRespDto;
import edu.fan.Dto.PaymentReqDto;
import edu.fan.Dto.PaymentRespDto;
import edu.fan.Dto.PrescriptionRespDto;
import edu.fan.Dto.ReciptRespDto;
import edu.fan.enums.AppointmentStatus;
import edu.fan.response_structure.ResponseStructure;
import edu.fan.service.AppointmentService;
import edu.fan.service.PatientService;
import edu.fan.service.PaymentService;
import edu.fan.service.ReciptService;

@RestController
public class PatientController {

	
	@Autowired
	PatientService patientService;
	
	@Autowired
	ReciptService reciptService;
	
	@Autowired
	PaymentService paymentService;
	
	@Autowired
	AppointmentService appointmentService;

	// now create method patient  take appointment of doctor
	
	//save patient
		@PostMapping("/patient")
		public ResponseEntity<ResponseStructure<PatientRespDto>> 
					savePatient(@RequestBody PatientReqDto patientReqDto){
			PatientRespDto p=patientService.savePatient(patientReqDto);
			
			ResponseStructure<PatientRespDto> rs=new ResponseStructure<PatientRespDto>();
			
			rs.setStatus(HttpStatus.CREATED.value());
			rs.setMessage("Patient saved successfully with given name"+" "+patientReqDto.getName());
			rs.setData(p);
			return new ResponseEntity<ResponseStructure<PatientRespDto>> (rs,HttpStatus.CREATED);
			
		}
		
	
	
	@PostMapping("/appointment")
	public ResponseEntity<ResponseStructure<AppointmentRespDto>> 
			saveAppointment(@RequestBody AppointmentReqDto appointmentReqDto){
		
		AppointmentRespDto appointment=appointmentService.saveAppointment(appointmentReqDto);
		
		ResponseStructure<AppointmentRespDto> rs=new ResponseStructure<AppointmentRespDto>();
		if(appointment.getStatus()==AppointmentStatus.BOOKED) {
			rs.setStatus(HttpStatus.FOUND.value());
			rs.setMessage("Appointment Booked Successfully!...");
			rs.setData(appointment);
			return new ResponseEntity<ResponseStructure<AppointmentRespDto>> (rs,HttpStatus.FOUND);
		}
		else {
			rs.setStatus(HttpStatus.FOUND.value());
			rs.setMessage("Doctor busy This Slot please  try another slot!...");
			rs.setData(appointment);
			return new ResponseEntity<ResponseStructure<AppointmentRespDto>> (rs,HttpStatus.FOUND);
		
		}
		
	}
	// patient make payment
	
	@PostMapping("/payment")
	public ResponseEntity<ResponseStructure<PaymentRespDto>>
			makePayment(@RequestBody PaymentReqDto dto){
				PaymentRespDto p=paymentService.makePayment(dto);
				ResponseStructure<PaymentRespDto> rs=new ResponseStructure<PaymentRespDto>();
				rs.setStatus(HttpStatus.OK.value());
				rs.setMessage("Payment done Successfully !...");
				rs.setData(p);
			return new ResponseEntity<ResponseStructure<PaymentRespDto>> (rs,HttpStatus.OK);
	}
	
	// patient can see its recipt (download) 
	@GetMapping("/recipt/{paymentId}")
	public ResponseEntity<ResponseStructure<ReciptRespDto>> 
		getRecipt(@PathVariable int paymentId){
		ReciptRespDto r=reciptService.generateRecipt(paymentId);
		
		ResponseStructure<ReciptRespDto> rs=new ResponseStructure<ReciptRespDto>();
		rs.setStatus(HttpStatus.OK.value());
		rs.setMessage("Recipt is found !... with given paymentId"+" "+paymentId);
		rs.setData(r);
		return new ResponseEntity<ResponseStructure<ReciptRespDto>> (rs,HttpStatus.OK);
	}
	
	// patient can see/get all appointments
	@GetMapping("/appointments/{patientId}")
	public ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> 
			getMyAppointment(@PathVariable int patientId){
		
		List<AppointmentRespDto>a=patientService.getMyAppointments(patientId);
		ResponseStructure<List<AppointmentRespDto>> rs=new ResponseStructure<List<AppointmentRespDto>>();
		rs.setStatus(HttpStatus.FOUND.value());
		rs.setMessage("Appointment list found with given patientId"+" "+patientId);
		rs.setData(a);
		return new ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> (rs,HttpStatus.FOUND);
		
	}
	// now patient can see it completed appointments by patientId and appointmentStatus
	@GetMapping("/appointmentStatus/{id}")
	public ResponseEntity<ResponseStructure<List<AppointmentRespDto>>>
			getMyAppointmentsByIdAppointmentStatus(@PathVariable int id ){
		List<AppointmentRespDto> a=patientService.getAppointmentByPatientIdAndAppointmentStatus(id);
		
		
		ResponseStructure<List<AppointmentRespDto>> rs=new ResponseStructure<List<AppointmentRespDto>>();
		rs.setStatus(HttpStatus.FOUND.value());
		rs.setMessage("Booked Appointments is found with given AppointmentId"+" "+id);
		rs.setData(a);
		return new ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> (rs,HttpStatus.FOUND);
	}
	
	// patient can see its all prescription by PatientId
	@GetMapping("/Allprescription/{id}")
	public ResponseEntity<ResponseStructure<List<PrescriptionRespDto>>> 
				getMyPrescriptionsById(@PathVariable int id) {
		
		List<PrescriptionRespDto> p=patientService.getMyAllPrescriptionById(id);
		
		ResponseStructure<List<PrescriptionRespDto>> rs=new ResponseStructure<List<PrescriptionRespDto>>();
		rs.setStatus(HttpStatus.FOUND.value());
		rs.setMessage("All prescriptions found with given patientId"+" "+id);
		rs.setData(p);
		return new ResponseEntity<ResponseStructure<List<PrescriptionRespDto>>> (rs,HttpStatus.FOUND);
	}
	
	// now patient can do payments if not done
	
	@PostMapping("/paymentProcess/{appointmentId}")
	public ResponseEntity<ResponseStructure<PaymentRespDto>> 
		paymentprocess(@PathVariable int appointmentId,@RequestBody PaymentReqDto dto){
		
		PaymentRespDto p=patientService.paymentProcess(appointmentId, dto);
		ResponseStructure<PaymentRespDto> rs=new ResponseStructure<PaymentRespDto>();
		
		try {
			rs.setStatus(HttpStatus.OK.value());
			rs.setMessage("Payment successfull done with this AppointmentId"+" "+appointmentId);
			rs.setData(p);
			return new ResponseEntity<ResponseStructure<PaymentRespDto>> (rs,HttpStatus.OK);
		}catch(RuntimeException e) {
			rs.setStatus(HttpStatus.OK.value());
			rs.setMessage(e.getMessage());
			rs.setData(null);
			return new ResponseEntity<ResponseStructure<PaymentRespDto>> (rs,HttpStatus.OK);
		}
	}
	
	// now patient can see its all payment history 
	@GetMapping("/paymentHistory/{patientId}")
	public ResponseEntity<ResponseStructure<List<PaymentRespDto>>>
			seeMyallPayments(@PathVariable int patientId){
		List<PaymentRespDto> payments=patientService.getMyallPaymentHistory(patientId);
		
		ResponseStructure<List<PaymentRespDto>> rs=new ResponseStructure<List<PaymentRespDto>>();
		
		
		
		try {
			if(payments ==null || payments.isEmpty()) {
				rs.setStatus(HttpStatus.NOT_FOUND.value());
				rs.setMessage("payment history not found for this PatientId"+" "+patientId);
				return new ResponseEntity<ResponseStructure<List<PaymentRespDto>>> (rs,HttpStatus.NOT_FOUND);
				
			}
			else {
				rs.setStatus(HttpStatus.FOUND.value());
				rs.setMessage("Payment history found for this patienntId"+" "+patientId);
				rs.setData(payments);
				return new ResponseEntity<ResponseStructure<List<PaymentRespDto>>> (rs,HttpStatus.FOUND);
			}
			
			
			
		}catch(RuntimeException e) {
			rs.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
			rs.setMessage(e.getMessage());
			
			return new ResponseEntity<ResponseStructure<List<PaymentRespDto>>> (rs,HttpStatus.OK);
		}
		
	}
	
	// now patient can see its recipt By patientId
	@GetMapping("/reciptdownload/{patientId}")
	public ResponseEntity<ResponseStructure<ReciptRespDto>> 
		getMyRecipt(@PathVariable int patientId){
		
		ReciptRespDto recipt=patientService.getMyrecipt(patientId);
		
		ResponseStructure<ReciptRespDto> rs=new ResponseStructure<ReciptRespDto>();
		
		try {
			rs.setStatus(HttpStatus.FOUND.value());
			rs.setMessage("Recipt found with given patientId"+" "+patientId);
			rs.setData(recipt);
			return new ResponseEntity<ResponseStructure<ReciptRespDto>> (rs,HttpStatus.FOUND);
			
		}catch(RuntimeException e){
			rs.setStatus(HttpStatus.NOT_FOUND.value());
			rs.setMessage(e.getMessage());
			return new ResponseEntity<ResponseStructure<ReciptRespDto>> (rs,HttpStatus.NOT_FOUND);
			
		}
		
		
	}
	
	
	
	
	
	
	
	
}
