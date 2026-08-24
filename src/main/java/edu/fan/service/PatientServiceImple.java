package edu.fan.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.AppointmentRespDto;
import edu.fan.Dto.PatientReqDto;
import edu.fan.Dto.PatientRespDto;
import edu.fan.Dto.PaymentReqDto;
import edu.fan.Dto.PaymentRespDto;
import edu.fan.Dto.PrescriptionIteamRespDto;
import edu.fan.Dto.PrescriptionRespDto;
import edu.fan.Dto.ReciptRespDto;
import edu.fan.entities.Appointment;
import edu.fan.entities.Doctor;
import edu.fan.entities.Patient;
import edu.fan.entities.Payment;
import edu.fan.entities.Prescription;
import edu.fan.entities.PrescriptionIteam;
import edu.fan.entities.Recipt;
import edu.fan.enums.AppointmentStatus;
import edu.fan.enums.PaymentStatus;
import edu.fan.repository.AppointmentRepository;
import edu.fan.repository.PatientRepository;
import edu.fan.repository.PaymentRepository;
import edu.fan.repository.PrescriptionRepository;
import edu.fan.repository.ReciptRepository;
@Service
public class PatientServiceImple implements PatientService{

	@Autowired
	ReciptRepository reciptRepository;
	
	@Autowired
	PaymentRepository paymentRepository;
	
	@Autowired
	PrescriptionRepository prescriptionRepository;
	
	@Autowired
	AppointmentRepository appointmentRepository;
	
	@Autowired
	PatientRepository patientRepository;
	
	@Override
	public PatientRespDto savePatient(PatientReqDto patientReqDto) {
		
		Patient p=new Patient();
		p.setName(patientReqDto.getName());
		p.setAge(patientReqDto.getAge());
		p.setAddress(patientReqDto.getAddress());
		p.setBloodgroup(patientReqDto.getBloodgroup());
		p.setGender(patientReqDto.getGender());
		p.setPhone(patientReqDto.getPhone());
		p.setEmail(patientReqDto.getEmail());
		p.setAddress(patientReqDto.getAddress());
		p.setPassword(patientReqDto.getPassword());
		
		
		Patient savedPatient=patientRepository.save(p);
		
		PatientRespDto response=new PatientRespDto();
		
		response.setId(savedPatient.getId());
		response.setName(savedPatient.getName());
		response.setAge(savedPatient.getAge());
		response.setBloodGroup(savedPatient.getBloodgroup());
		response.setGender(savedPatient.getGender());
		response.setAddress(savedPatient.getAddress());
		response.setEmail(savedPatient.getEmail());
		response.setPhone(savedPatient.getPhone());
		return response;
				
	}

	// patient can see/get all appointments
	@Override
	public List<AppointmentRespDto> getMyAppointments(int patientId) {
		List<Appointment>appointments=appointmentRepository.findByPatientId(patientId);
		
		if(appointments.isEmpty()) {
			throw new RuntimeException("Appointment not found with given patientId"+" "+patientId);
		}
		 // if found then we get list of appointments so ,create appointment list 1st
		List<AppointmentRespDto> appointmentList=new ArrayList<AppointmentRespDto>();
		// list of appointments 1 by 1 we hv to set into AppointmentRespDto so we need for each loop.
		
		for(Appointment a:appointments) {
			// create AppointmentRespDto obj and set 1 by 1 appointment from list obj.
			AppointmentRespDto response=new AppointmentRespDto();
			response.setAppointmentId(a.getId());
			response.setAppointmentDate(a.getAppointmentdate());
			response.setAppointmentTime(a.getAppointmenttime());
			response.setDoctorName(a.getDoctor().getName());
			response.setPatientName(a.getPatient().getName());
			response.setStatus(a.getStatus());
			//now add this response obj into appointmentList 1 by 1 
			appointmentList.add(response);
		}
				
		//now return all responseList
		return appointmentList;
		
	}// end of method

	// patient can see its Completed appointment 
	@Override
	public List<AppointmentRespDto> getAppointmentByPatientIdAndAppointmentStatus(int patientId
			) {
		
		List<Appointment>appointments=appointmentRepository
				.findByPatientIdAndStatus(patientId, AppointmentStatus.BOOKED);
		
		// now check which appointment status is BOOKED.
		
		List<AppointmentRespDto> appointmentList=new ArrayList<AppointmentRespDto>();
		
		// now we get many appointments so to add into appointmentList use for each loop ,so add 1 by 1
		for(Appointment a:appointments) {
			
			// now create responseDto obj
			AppointmentRespDto response=new AppointmentRespDto();
			response.setAppointmentId(a.getId());
			response.setAppointmentDate(a.getAppointmentdate());
			response.setAppointmentTime(a.getAppointmenttime());
			response.setPatientName(a.getPatient().getName());
			response.setDoctorName(a.getDoctor().getName());
			response.setStatus(a.getStatus());
			
			//now 1 by 1 add this appointments in appointmentList,so
			
			appointmentList.add(response);
			}
		// now return apppointmentList of AppointmentRespDto type
		return appointmentList;
			
	} //end of method

	

	//Now patient can see its all prescriptions by PatientId
	@Override
	public List<PrescriptionRespDto> getMyAllPrescriptionById(int patientId) {
		
		List<Prescription>prescriptions=prescriptionRepository.findByPatientId(patientId);
		//now from this list 1 by 1 we need to add in my PrescriptionRespDto list,
		
		List<PrescriptionRespDto> prescriptionList=new ArrayList<PrescriptionRespDto>();
		
		// use for each so that 1 by 1 prescription will add into this prescriptionList
		// converting prescriptionList into Prescription Entity class 
		for(Prescription p:prescriptions) {
			//now create responseDto obj and 1 by 1 prescription add into PrescriptionList ob
			
			PrescriptionRespDto response=new PrescriptionRespDto();
			
			response.setPrescriptionId(p.getId());
			response.setAppointmentId(p.getAppointment().getId());
			response.setPatientName(p.getPatient().getName());
			response.setDoctorName(p.getDoctor().getName());
			response.setDiagnosis(p.getDiagnosis());
			response.setNotes(p.getNotes());
			
			//response.setMedicines(p.getPrescriptionIteams().); list type so we need list
			
			//now PrescriptionRespDto has a varibale PrescriptionIteamRespDto list type so , 
			//1st find list then 1 by 1 add in res
			
			List<PrescriptionIteam> prescriptionIteam=p.getPrescriptionIteams(); // here we got medicineList
			
			//PrescriptionRespdto has variable PresciptionIteamRespDto list type ,so create obj then add
			List<PrescriptionIteamRespDto> prescriptionIteamList=new ArrayList<PrescriptionIteamRespDto>();
			
			for(PrescriptionIteam pI:prescriptionIteam) {
				//now PrescriptionIteamRespDto  has a variable medicines ,so add all medicines in 1 by 1,
				// in prescriptionIteam
				
				
				PrescriptionIteamRespDto iteamResponse=new PrescriptionIteamRespDto();
				
				iteamResponse.setMedicineName(pI.getMedicine().getName());
				iteamResponse.setCompanyName(pI.getMedicine().getCompany());
				iteamResponse.setMorning(pI.getMorning());
				iteamResponse.setAfternoon(pI.getAfternoon());
				iteamResponse.setEvening(pI.getEvening());
				iteamResponse.setPrice(pI.getMedicine().getPrice());
				//now add this 1 by 1 medicine into PrescriptionIteamList obj
				prescriptionIteamList.add(iteamResponse); 
			}
			//now add into response all prescriptionIteam all medicines 
			response.setMedicines(prescriptionIteamList);
			
			prescriptionList.add(response); // here we r adding prescriptionList into main response.
		}// end of 1st for loop
		
		
		
		
		// return prescritionList type response 
		return prescriptionList; 
	}

	// now Patient can do payment if not done 
	@Override
	public PaymentRespDto paymentProcess(int appointmentId, PaymentReqDto paymentReqDto) {
		
		Appointment appointment=appointmentRepository.findById(appointmentId)
				.orElseThrow(()->new RuntimeException("Appointment not found with given AppointmentId"+" "+appointmentId));
		// if appointment find then check payment is done or not
		
		if(appointment.getPayment() != null) {
			throw new RuntimeException("Payment already done by this appointmentId"+" "+appointmentId);
		}
		Patient existingPatient=appointment.getPatient();
		Doctor  existingDoctor=appointment.getDoctor();  // based on doctorConsultation fee patient can pay
		double amount=existingDoctor.getConsultationfees();
		
		Payment p=new Payment();
		// now check out doctor fees then then pay
		p.setAppointment(appointment);
		p.setPatient(existingPatient);
		p.setDoctor(existingDoctor);
		p.setPaymentdate(LocalDate.now());
		p.setPaymenttime(LocalTime.now());
		p.setMode(paymentReqDto.getPaymentMode());
		p.setStatus(PaymentStatus.SUCCESS);
		p.setAmount(amount);
		
		Payment savedPayment=paymentRepository.save(p);
		//now payment entity has recipt obj so create recipt obj
		 
		Recipt r=new Recipt();
		String reciptNo="RECT"+UUID.randomUUID().toString().substring(0,8);
		r.setReciptno(reciptNo);
		r.setGeneratedate(LocalDate.now());
		r.setGeneratedTime(LocalTime.now());
		r.setPayment(savedPayment);   // set this recipt for this payment
		Recipt savedRecipt=reciptRepository.save(r); // after saving recipt set as payment
		       
		savedPayment.setRecipt(savedRecipt);
		
		
		
		
		
		// create response objectand send back to controller
		PaymentRespDto response=new PaymentRespDto();
		
		response.setAppointmentId(savedPayment.getAppointment().getId());
		response.setDoctorName(savedPayment.getDoctor().getName());
		response.setPatientName(savedPayment.getPatient().getName());
		response.setPaymentDate(savedPayment.getPaymentdate());
		response.setPaymentTime(savedPayment.getPaymenttime());
		response.setPaymentId(savedPayment.getId());
		response.setAmount(savedPayment.getAmount());
		response.setPaymentStatus(savedPayment.getStatus());
		response.setPaymentMode(savedPayment.getMode());
		response.setReciptNo(savedPayment.getRecipt().getReciptno());
		
		return response ;
		
	}

	@Override
	public List<PaymentRespDto> getMyallPaymentHistory(int patientId) {
		
		Patient patient=patientRepository.findById(patientId)
				.orElseThrow( ()-> new RuntimeException("Patient not found with patientId"+" "+patientId)) ;
		
		List<Payment>payments=patient.getPayments();
		
		List<PaymentRespDto> paymentlist=new ArrayList<PaymentRespDto>(); // yeh return karna hai
		
		for(Payment pay:payments) {
			
			PaymentRespDto paymentResponse=new PaymentRespDto();
			paymentResponse.setAppointmentId(pay.getAppointment().getId());
			paymentResponse.setPaymentId(pay.getPatient().getId());
			paymentResponse.setPatientName(pay.getPatient().getName());
			paymentResponse.setDoctorName(pay.getDoctor().getName());
			paymentResponse.setAmount(pay.getAmount());
			paymentResponse.setPaymentMode(pay.getMode());
			paymentResponse.setPaymentStatus(pay.getStatus());
			paymentResponse.setPaymentDate(pay.getPaymentdate());
			paymentResponse.setPaymentTime(pay.getPaymenttime());
			paymentResponse.setPaymentMode(pay.getMode());
			paymentResponse.setReciptNo(pay.getRecipt().getReciptno());
			paymentResponse.setPaymentId(pay.getId());
			
			if(pay.getRecipt() !=null) {
				paymentResponse.setReciptNo(pay.getRecipt().getReciptno());
			}
			
			paymentlist.add(paymentResponse);
		}
		return paymentlist;
	}

	
	
	
	// now patient can see its recipt By patientId 
	
	@Override
	  public ReciptRespDto getMyrecipt(int paymentId) { 
	 Optional<Recipt> recipt=reciptRepository.findByPaymentId(paymentId);
	  if(recipt.isEmpty()) {
	 throw new RuntimeException("Recipt not found with given paymentId"+" "+paymentId); 
	  	}
	  Recipt existingRecipt=recipt.get();
	  
	  ReciptRespDto response=new   ReciptRespDto(); 
	  response.setReciptId(existingRecipt.getId()); 
	  response.setReciptNo(existingRecipt.getReciptno()); 
	  response.setPatientName(existingRecipt.getPayment().getPatient().getName());
	  response.setDoctorName(existingRecipt.getPayment().getDoctor().getName());
	  response.setPaymentMode(existingRecipt.getPayment().getMode());
	  response.setPaymentStatus(existingRecipt.getPayment().getStatus()); 
	  response.setGeneratedDate(existingRecipt.getGeneratedate()); 
	  response.setGeneratedTime(existingRecipt.getGeneratedTime()); 
	  response.setAmount(existingRecipt.getPayment().getAmount()); 
	  response.setPaymentId(existingRecipt.getPayment().getId()); 
	  
	  return response; 
	  			
	  
	  
	
	  }

}
