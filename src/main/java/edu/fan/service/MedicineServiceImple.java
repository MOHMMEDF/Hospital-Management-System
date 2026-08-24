package edu.fan.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.MedicineReqDto;
import edu.fan.Dto.MedicineRespDto;
import edu.fan.entities.Medicine;
import edu.fan.repository.MedicineRepository;

@Service
public class MedicineServiceImple implements MedicineService{

	@Autowired
	 MedicineRepository medicineRepository;
	
	@Override
	public MedicineRespDto saveMedicine(MedicineReqDto medicineReqDto) {

		Medicine m=new Medicine();
		m.setName(medicineReqDto.getName());
		m.setCompany(medicineReqDto.getCompany());
		m.setPrice(medicineReqDto.getPrice());
		m.setStock(medicineReqDto.getStock());
		Medicine savedMedicine=medicineRepository.save(m);
		
		MedicineRespDto response=new MedicineRespDto();
		response.setId(savedMedicine.getId());
		response.setName(savedMedicine.getName());
		response.setCompany(savedMedicine.getCompany());
		response.setPrice(savedMedicine.getPrice());
		response.setStock(savedMedicine.getStock());
		return response;

		
	}

	// now hospital/admin can see all medicines presnt in hospital
	@Override
	public List<MedicineRespDto> getAllMedicines() {
		List<Medicine> medicines=medicineRepository.findAll();
		
		//now list of medicines we got now we want to iterate 1 by 1 medicine
		
		List<MedicineRespDto> medicineList=new ArrayList<MedicineRespDto>();
		
		for(Medicine m:medicines) {
			
			MedicineRespDto response=new MedicineRespDto();
			
			response.setId(m.getId());
			response.setName(m.getName());
			response.setCompany(m.getCompany());;
			response.setPrice(m.getPrice());
			response.setStock(m.getStock());
			
			//now add 1 by 1 medicine into list 
			
			medicineList.add(response);
		}
		
		return medicineList;
	}

	
	
	
}
