package edu.fan.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.PaymentReqDto;
import edu.fan.Dto.PaymentRespDto;
import edu.fan.entities.Appointment;
import edu.fan.entities.Doctor;
import edu.fan.entities.Patient;
import edu.fan.entities.Payment;
import edu.fan.enums.AppointmentStatus;
import edu.fan.enums.PaymentStatus;
import edu.fan.repository.AppointmentRepository;
import edu.fan.repository.DoctorRepository;
import edu.fan.repository.PaymentRepository;

@Service
public class PaymentServiceImple implements PaymentService{

	@Autowired
	DoctorRepository doctorRepository;
	
	@Autowired
	PaymentRepository paymentRepository;

	@Autowired
	AppointmentRepository appointmentRepository;
	
	@Override
	public PaymentRespDto makePayment(PaymentReqDto dto) {
		// 1 find appointment
		Appointment appointment=appointmentRepository.findById(dto.getAppointmentId())
		.orElseThrow( ()->new 
				RuntimeException("Appointment not found with given appointmentId"+" "+dto.getAppointmentId()));
		// 2 check doctor consultation complete or not ,and prescription complete or not
		
		if(appointment.getPrescription() ==null) {
			throw new RuntimeException("Doctor Consultation not completed !...");
		}
		// 3 check payment done or not
		Optional<Payment> payment=paymentRepository.findByAppointment(appointment);
		if(payment.isPresent()) {
			throw new RuntimeException("Payment already done !...");
		}
		// 3 findout doctor which doctor is consulted this patient, appointment entity has doctor obj
		Doctor doctor=appointment.getDoctor();
		
		// 4 findout patient for this appointment ,appointment entity has Patient obj
		
		Patient patient=appointment.getPatient();
		
		 // 5 now check doctor consultation fees
		
		double amount=doctor.getConsultationfees();
		
		
		// 6 now create payment obj
		
		Payment p=new Payment();
		p.setAppointment(appointment);
		p.setPatient(patient);
		p.setDoctor(doctor);
		p.setAmount(amount);
		p.setMode(dto.getPaymentMode());
		p.setStatus(PaymentStatus.SUCCESS);
		p.setPaymentdate(LocalDate.now());
		p.setPaymenttime(LocalTime.now());
		
		// save payment
		Payment savedPayment=paymentRepository.save(p);
		
		// now update appointment ,bcz appointmnt entity has payment na,so reflect in database also.
		
		appointment.setStatus(AppointmentStatus.COMPLETED);
		appointment.setPayment(savedPayment);
		
		// now create Response Object 
		
		PaymentRespDto response=new PaymentRespDto();
		response.setAppointmentId(savedPayment.getId());
		response.setPaymentId(savedPayment.getId());
		response.setPatientName(savedPayment.getPatient().getName());
		response.setDoctorName(savedPayment.getDoctor().getName());
		response.setAmount(savedPayment.getAmount());
		response.setPaymentMode(savedPayment.getMode());
		response.setPaymentStatus(savedPayment.getStatus());
		response.setPaymentDate(savedPayment.getPaymentdate());
		response.setPaymentTime(savedPayment.getPaymenttime());
		
		return response;
	}
	
	

}
