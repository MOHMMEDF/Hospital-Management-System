package edu.fan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.NurseReqDto;
import edu.fan.Dto.NurseRespDto;
import edu.fan.entities.Nurse;
import edu.fan.repository.NurseRepository;
@Service
public class NurseServiceImple implements NurseService{

	@Autowired
	NurseRepository nurseRepository;
	
	@Override
	public NurseRespDto saveNurse(NurseReqDto nurseReqDto) {

		Nurse n=new Nurse();
		n.setName(nurseReqDto.getName());
		n.setDepartment(nurseReqDto.getDepartment());
		n.setExperiance(nurseReqDto.getExperiance());
		n.setShift(nurseReqDto.getShift());
		n.setPhone(nurseReqDto.getPhone());
		n.setEmail(nurseReqDto.getEmail());
		n.setPassword(nurseReqDto.getPassword());
		
		Nurse savedNurse=nurseRepository.save(n);
		
		NurseRespDto response=new NurseRespDto();
		response.setId(savedNurse.getId());
		response.setName(savedNurse.getName());
		response.setDepartment(savedNurse.getDepartment());
		response.setExperiance(savedNurse.getExperiance());
		response.setShift(savedNurse.getShift());
		response.setPhone(savedNurse.getPhone());
		response.setEmail(savedNurse.getEmail());
		
		return response;

		
		
		
	}

}
