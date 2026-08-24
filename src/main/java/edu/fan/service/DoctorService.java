package edu.fan.service;



import java.util.List;

import edu.fan.Dto.AppointmentRespDto;
import edu.fan.Dto.DoctorReqDto;
import edu.fan.Dto.DoctorRespDto;
import edu.fan.Dto.PrescriptionReqDto;
import edu.fan.Dto.PrescriptionRespDto;

public interface DoctorService {

	public DoctorRespDto saveDoctor(DoctorReqDto doctorReqDto);
	
	
	public PrescriptionRespDto createPrescription(PrescriptionReqDto dto);
	
	//now doctor can see today's appointment by AppointmentDate
	public List<AppointmentRespDto> getTodaysAppointment();
	
	// now doctor can see its all appointment ByDocorId
	public List<AppointmentRespDto> getMyallAppointmentByDoctorId(int doctorId);
}
