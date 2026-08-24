package edu.fan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import edu.fan.Dto.DoctorReqDto;
import edu.fan.Dto.DoctorRespDto;
import edu.fan.Dto.MedicineReqDto;
import edu.fan.Dto.MedicineRespDto;
import edu.fan.Dto.NurseReqDto;
import edu.fan.Dto.NurseRespDto;
import edu.fan.response_structure.ResponseStructure;
import edu.fan.service.DoctorService;
import edu.fan.service.MedicineService;
import edu.fan.service.NurseService;

public class AdminController {

	@Autowired
	MedicineService medicineService;
	
	@Autowired
	DoctorService doctorService;
	
	@Autowired
	NurseService nurseService;
	
	// save Medicine
		@PostMapping("/medicine")
		public ResponseEntity<ResponseStructure<MedicineRespDto>> 
					saveMedicine(@RequestBody MedicineReqDto medicineReqDto){
			MedicineRespDto m=medicineService.saveMedicine(medicineReqDto);
			
			ResponseStructure<MedicineRespDto> rs=new ResponseStructure<MedicineRespDto>();
			
			rs.setStatus(HttpStatus.CREATED.value());
			rs.setMessage("Medicine added successfully with gievn name"+" "+medicineReqDto.getName());
			rs.setData(m);
			return new ResponseEntity<ResponseStructure<MedicineRespDto>> (rs,HttpStatus.CREATED);
		}
		
		
		//  save doctor
		@PostMapping("/doctor")
		public ResponseEntity<ResponseStructure<DoctorRespDto>> 
						saveDoctor(@RequestBody DoctorReqDto doctorReqDto){
			DoctorRespDto d=doctorService.saveDoctor(doctorReqDto);
			
			ResponseStructure<DoctorRespDto> rs=new ResponseStructure<DoctorRespDto>();
			rs.setStatus(HttpStatus.CREATED.value());
			rs.setMessage("Doctor Added sucessfully with name"+" "+doctorReqDto.getName());
			rs.setData(d);
			return new ResponseEntity<ResponseStructure<DoctorRespDto>> (rs,HttpStatus.CREATED);
			
		}
		

		// now save Nurse 
		
		@PostMapping("/nurse")
		public ResponseEntity<ResponseStructure<NurseRespDto>> 
					saveNurse(@RequestBody NurseReqDto nurseReqDto){
			
			NurseRespDto n=nurseService.saveNurse(nurseReqDto);
			ResponseStructure<NurseRespDto> rs=new ResponseStructure<NurseRespDto>();
			rs.setStatus(HttpStatus.CREATED.value());
			rs.setMessage("Nurse Added successfully with given name"+" "+nurseReqDto.getName());
			rs.setData(n);
			
			return new ResponseEntity<ResponseStructure<NurseRespDto>>  (rs,HttpStatus.CREATED);
			
			
		}
		
		// now admin can see all medicines present in hospital 
		@GetMapping("/medicines")
		public ResponseEntity<ResponseStructure<List<MedicineRespDto>>>
				getAllMedicines(){
			
			List<MedicineRespDto> medicines=medicineService.getAllMedicines();
			
			ResponseStructure<List<MedicineRespDto>> rs=new ResponseStructure<List<MedicineRespDto>>();
			
			rs.setStatus(HttpStatus.FOUND.value());
			rs.setMessage("All medicines found which r present in our hospital ");
			rs.setData(medicines);
			
			return new ResponseEntity<ResponseStructure<List<MedicineRespDto>>>  (rs,HttpStatus.FOUND);
		}
		
		
		
}
