package edu.fan.service;

import java.util.List;

import edu.fan.Dto.MedicineReqDto;
import edu.fan.Dto.MedicineRespDto;

public interface MedicineService {

	// hospital/admin can save medicine
	public MedicineRespDto saveMedicine(MedicineReqDto medicineReqDto);
	
	// Hospital/Admin can see all medicines present in hospital 
	
	public List<MedicineRespDto> getAllMedicines();
}
