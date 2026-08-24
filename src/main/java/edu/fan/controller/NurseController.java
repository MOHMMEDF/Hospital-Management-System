package edu.fan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import edu.fan.Dto.PatientVitalsReqDto;
import edu.fan.Dto.PatientVitalsRespDto;
import edu.fan.response_structure.ResponseStructure;
import edu.fan.service.PatientVitalsService;

public class NurseController {

	@Autowired
	PatientVitalsService patientVitalsService;

	// create method so nurse will check patientVitals
	@PostMapping("/patientVitals")
	public ResponseEntity<ResponseStructure<PatientVitalsRespDto>> 
			savePatientVitals(@RequestBody PatientVitalsReqDto dto){
		
		PatientVitalsRespDto p=patientVitalsService.savePatientVitals(dto);
		
		ResponseStructure<PatientVitalsRespDto> rs=new ResponseStructure<PatientVitalsRespDto>();
		rs.setStatus(HttpStatus.FOUND.value());
		rs.setMessage("Patient Vitals saved successfully");
		rs.setData(p);
		return new ResponseEntity<ResponseStructure<PatientVitalsRespDto>> (rs,HttpStatus.FOUND);
	}
	
	
	
	
}
