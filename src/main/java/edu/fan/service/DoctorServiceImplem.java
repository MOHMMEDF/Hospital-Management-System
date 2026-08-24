package edu.fan.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.AppointmentRespDto;
import edu.fan.Dto.DoctorReqDto;
import edu.fan.Dto.DoctorRespDto;
import edu.fan.Dto.PrescriptionIteamReqDto;
import edu.fan.Dto.PrescriptionIteamRespDto;
import edu.fan.Dto.PrescriptionReqDto;
import edu.fan.Dto.PrescriptionRespDto;
import edu.fan.entities.Appointment;
import edu.fan.entities.Doctor;
import edu.fan.entities.Medicine;
import edu.fan.entities.Prescription;
import edu.fan.entities.PrescriptionIteam;
import edu.fan.repository.AppointmentRepository;
import edu.fan.repository.DoctorRepository;
import edu.fan.repository.MedicineRepository;
import edu.fan.repository.PrescriptionIteamRepository;
import edu.fan.repository.PrescriptionRepository;
@Service
public class DoctorServiceImplem implements DoctorService{

	@Autowired
	PrescriptionIteamRepository prescriptionIteamRepository;
	
	@Autowired
	MedicineRepository medicineRepository;
	
	@Autowired
	PrescriptionRepository prescriptionRepository;
	
	@Autowired
	AppointmentRepository appointmentRepository;
	
	@Autowired
	DoctorRepository doctorRepository;
	
	// to save doctor 
	@Override
	public DoctorRespDto saveDoctor(DoctorReqDto doctorReqDto) {

		Doctor d=new Doctor();
		d.setName(doctorReqDto.getName());
		d.setQualification(doctorReqDto.getQualification());
		d.setEmail(doctorReqDto.getEmail());
		d.setExperiance(doctorReqDto.getExperiance());
		d.setConsultationfees(doctorReqDto.getConsultationfees());
		d.setSpecialization(doctorReqDto.getSpecialization());
		d.setPhone(doctorReqDto.getPhone());
		d.setPassword(doctorReqDto.getPassword());
		
		Doctor savedoctor=doctorRepository.save(d);

		// create response object to forward to controller
		
		DoctorRespDto response=new DoctorRespDto();
		
		response.setId(savedoctor.getId());
		response.setName(savedoctor.getName());
		response.setQualification(savedoctor.getQualification());
		response.setSpecialization(savedoctor.getSpecialization());
		response.setExperiance(savedoctor.getExperiance());
		response.setConsultationfees(savedoctor.getConsultationfees());
		response.setPhone(savedoctor.getPhone());
		response.setEmail(savedoctor.getEmail());
		
		
		
		
		return response;
	}

	@Override
	public PrescriptionRespDto createPrescription(PrescriptionReqDto dto) {
		// check appointment 1st
		Appointment appointment=appointmentRepository.findById(dto.getAppointmentId())
				.orElseThrow(  ()->new RuntimeException("Appointment Id not found for this appointment"+" "+dto.getAppointmentId()) );
		
		//check patient Vitals completed or not if completed then only doctor can write prescription
		if(appointment.getPatientVitals() ==null) {
			throw new RuntimeException("Patient Vitals Not completed !...");
		}
		//check if doctor write already prescription if not then doctor can write prescription
		//Id zero check bcz  proxy object not be null but its  ID always 0  ---
		if(appointment.getPrescription() != null ) {
			throw new RuntimeException("Prescription already given !...");
		}
		//now write prescription create prescription obj and set
		Prescription prescription=new Prescription();
		prescription.setDiagnosis(dto.getDiagnosis());
		prescription.setNotes(dto.getNotes());
		prescription.setDate(LocalDate.now());
		 // set realtionShip also , in Appointment entity already patient and Doctor obj available
		prescription.setAppointment(appointment);
		prescription.setPatient(appointment.getPatient());
		prescription.setDoctor(appointment.getDoctor());
		
		//now save Prescription ,Parent save first always ,bcz prescriptionIteam need prescriptionId
		
		// create PrescriptionIteam list ,bcz doctor can write many prescription i.e many prescription.
		
		List<PrescriptionIteam> listMedicines=new ArrayList<PrescriptionIteam>();
		
		// now doctor can write many medicines so we need loop,and from PrescriptionIteamReqDto doctor send 
		// prescription so datatype is PrescriptionIteamReqDto
		for(PrescriptionIteamReqDto dtoMedicine: dto.getMedicines()) {
			
			Medicine medicine=medicineRepository.findById(dtoMedicine.getMedicineId())
			.orElseThrow( ()-> new RuntimeException
					("Medicine not found with given Id"+" "+dtoMedicine.getMedicineId()));
			//check medicine stock if available in stock then doctor can give
			
			if(medicine.getStock() <=0) {
				throw new RuntimeException("Medicine out of stock with given medicineName"+" "+medicine.getName());
			}
			// now suppose doctor write this medicine so minus 1 from stock 
			
			medicine.setStock(medicine.getStock()  -  1);
			medicineRepository.save(medicine);
			//now create PrescriptionIteam obj
			PrescriptionIteam pIteam=new PrescriptionIteam(); // for medicines 
			
			//pIteam.setId(medicine.getId());
			pIteam.setMedicine(medicine);
			pIteam.setMorning(dtoMedicine.getMorning());
			pIteam.setAfternoon(dtoMedicine.getAfternoon());
			pIteam.setEvening(dtoMedicine.getEvening());
			pIteam.setPrescription(prescription);
			
			//now add this medicine into listMedicines
			listMedicines.add(pIteam);
			
		}
		//now set Medicines into prescription
		
		prescription.setPrescriptionIteams(listMedicines);
		//now save prescription ,in prescription entity hv PrescriptionIteam cascade type all so save Parent
		// child also save Prescription is Parent
		Prescription savedPrescription=prescriptionRepository.save(prescription);
		
		//now update appointment and it will reflect also in our database.
		
		appointment.setPrescription(savedPrescription);
		appointmentRepository.save(appointment); // update appointment also in our database.
		
		// now create response dto
		
		PrescriptionRespDto response=new PrescriptionRespDto();
		response.setAppointmentId(appointment.getId());
		response.setPatientName(savedPrescription.getPatient().getName());
		response.setDoctorName(savedPrescription.getDoctor().getName());
		response.setDiagnosis(savedPrescription.getDiagnosis());
		response.setNotes(savedPrescription.getNotes() );
		response.setPrescriptionDate(savedPrescription.getDate());
		 // now convert prescriptionReqDto entity list to responseDto list,
		// in PrescriptionReqdto class has list<prescriptioniteamReqDto> bcz doctor send many medicine.
		
		List<PrescriptionIteamRespDto> prescriptionResponseList=new ArrayList<PrescriptionIteamRespDto>();
		
		// in this has list so we need loop to..
		for(PrescriptionIteam iteamsDto:savedPrescription.getPrescriptionIteams()) {
			// now create PrescriptionIteam response obj
			PrescriptionIteamRespDto pIteamResponse=new PrescriptionIteamRespDto();
			pIteamResponse.setMedicineName(iteamsDto.getMedicine().getName());
			pIteamResponse.setCompanyName(iteamsDto.getMedicine().getCompany());
			pIteamResponse.setMorning(iteamsDto.getMorning());
			pIteamResponse.setAfternoon(iteamsDto.getAfternoon());
			pIteamResponse.setEvening(iteamsDto.getEvening());
			pIteamResponse.setPrice(iteamsDto.getMedicine().getPrice());
			
			// now add this PrescriptionIteam into prescriptionResponseList 
			prescriptionResponseList.add(pIteamResponse);
		}
		
		// now in the response set medicines 
		response.setMedicines(prescriptionResponseList); // here we r setting ,
		//list of medicines into prescriptionIteam entity
		
		
		return response;
		
		
	}

	@Override
	public List<AppointmentRespDto> getTodaysAppointment() {
		
		List<Appointment> appointments=appointmentRepository.findByAppointmentdate(LocalDate.now());
		
		List<AppointmentRespDto> appointmentList=new ArrayList<AppointmentRespDto>();
		
		for(Appointment a:appointments) {
			AppointmentRespDto appointment=new AppointmentRespDto();
			appointment.setAppointmentId(a.getId());
			appointment.setAppointmentDate(a.getAppointmentdate());
			appointment.setAppointmentTime(a.getAppointmenttime());
			appointment.setAppointmentTime(a.getAppointmenttime());
			appointment.setPatientName(a.getPatient().getName());
			appointment.setDoctorName(a.getDoctor().getName());
			appointment.setStatus(a.getStatus());
			
			appointmentList.add(appointment);
		}
		return appointmentList;
	}

	//now doctor can see its all appointmentBy doctor Id
	@Override
	public List<AppointmentRespDto> getMyallAppointmentByDoctorId(int doctorId) {
		List<Appointment> appointments=appointmentRepository.findByDoctorId(doctorId);
				
		if(appointments.isEmpty()) {
			throw new RuntimeException("Appointments Not found with given DoctorId"+" "+doctorId);
		}
		//now we got list of appointments so,we need for loop to iterate 1 by 1 apoointments from list.
		
		List<AppointmentRespDto> appointmentList=new ArrayList<AppointmentRespDto>();
		
		for(Appointment a:appointments) {
			
			AppointmentRespDto appt=new AppointmentRespDto();
			appt.setAppointmentId(a.getId());
			appt.setAppointmentDate(a.getAppointmentdate());
			appt.setAppointmentTime(a.getAppointmenttime());
			appt.setDoctorName(a.getDoctor().getName());
			appt.setPatientName(a.getPatient().getName());
			appt.setStatus(a.getStatus());
			
			//now add this appt object in list of AppointmentRespDto type
			
			appointmentList.add(appt);
		}
		return appointmentList;
		
	}

	
	
	
	
	
	

	
}
