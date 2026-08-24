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

import edu.fan.Dto.AppointmentRespDto;
import edu.fan.Dto.PrescriptionReqDto;
import edu.fan.Dto.PrescriptionRespDto;
import edu.fan.response_structure.ResponseStructure;
import edu.fan.service.DoctorService;

@RestController
public class DoctorController {

	@Autowired
	DoctorService doctorService;
	@PostMapping("/prescription")
	public ResponseEntity<ResponseStructure<PrescriptionRespDto>> 
		createPrescription(@RequestBody PrescriptionReqDto dto){
		
		PrescriptionRespDto p=doctorService.createPrescription(dto);
		
		ResponseStructure< PrescriptionRespDto> rs=new ResponseStructure<PrescriptionRespDto>();
		rs.setStatus(HttpStatus.CREATED.value());
		rs.setMessage("Prescription created with this appointmentId"+" "+dto.getAppointmentId());
		rs.setData(p);
		return new ResponseEntity<ResponseStructure<PrescriptionRespDto>> (rs,HttpStatus.CREATED);
		}
	
	//now doctor can see todays  appointment
	@GetMapping("/appointments")
	public ResponseEntity<ResponseStructure<List<AppointmentRespDto>>>
	seeTodaysAppointment(){
		List<AppointmentRespDto> appointments=doctorService.getTodaysAppointment();
		
		ResponseStructure<List<AppointmentRespDto>> rs=new ResponseStructure<List<AppointmentRespDto>>();
		
		rs.setStatus(HttpStatus.FOUND.value());
		rs.setMessage("Today's all appointments found ");
		rs.setData(appointments);
		return new ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> (rs,HttpStatus.FOUND);
	}
	
	//now  doctor can see all appointmentsBy doctorId
	@GetMapping("/appointments/doctor/{doctorId}")
	public ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> 
		getMyallAppointments(@PathVariable int doctorId){
		
		List<AppointmentRespDto> appointments=doctorService.getMyallAppointmentByDoctorId(doctorId);
		
		ResponseStructure<List<AppointmentRespDto>> rs=new ResponseStructure<List<AppointmentRespDto>>();

		
		try {

			rs.setStatus(HttpStatus.FOUND.value());
			rs.setMessage("Appointments found with given doctorId"+" "+doctorId);
			rs.setData(appointments);
			
			return new ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> (rs,HttpStatus.FOUND);
			
		} catch (RuntimeException e) {

			rs.setStatus(HttpStatus.NOT_FOUND.value());
			rs.setMessage(e.getMessage());
			rs.setData(null);
			
			return new ResponseEntity<ResponseStructure<List<AppointmentRespDto>>> (rs,HttpStatus.FOUND);
			
		}
		
	}
	
}
