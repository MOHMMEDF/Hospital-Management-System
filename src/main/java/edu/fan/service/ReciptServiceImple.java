package edu.fan.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.fan.Dto.ReciptRespDto;
import edu.fan.entities.Payment;
import edu.fan.entities.Recipt;
import edu.fan.enums.PaymentStatus;
import edu.fan.repository.PaymentRepository;
import edu.fan.repository.ReciptRepository;

@Service
public class ReciptServiceImple implements ReciptService{

	@Autowired
	ReciptRepository reciptRepository;
	
	@Autowired
	PaymentRepository paymentRepository;
	
	
	// generate a recipt by hospital
	@Override
	public ReciptRespDto generateRecipt(int paymentId) {
		// 1 find paymentId
		Payment payment=paymentRepository.findById(paymentId)
				.orElseThrow( ()->new 
						RuntimeException("Payment not found with given paymentId"+" "+paymentId));
		// 2 check payment is success or not
		if(payment.getStatus() != PaymentStatus.SUCCESS) {
			throw new RuntimeException("Payment is not completed !...");
		}
		// 3 check recipt already genearted or not ,bcz 1 payment 1 recipt.
		if(payment.getRecipt() !=null ) {
			throw new RuntimeException("Receipt already generated !...");
		}
		// 4 now create recipt obj
		Recipt r=new Recipt();
		// for reciptno auto generated use this
		
		String reciptNo="RCPT"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
		r.setReciptno(reciptNo);
		r.setPayment(payment);
		r.setGeneratedate(LocalDate.now());
		r.setGeneratedTime(LocalTime.now());
		
		Recipt savedRecipt=reciptRepository.save(r);
		
		// now recipt entity has Payment ,so update payment
		// payment table not contain recipt reference 
		payment.setRecipt(savedRecipt);
		paymentRepository.save(payment);
		
		// create ReciptresponseDto obj
		
		ReciptRespDto response=new ReciptRespDto();
		response.setReciptId(savedRecipt.getId());
		response.setReciptNo(savedRecipt.getReciptno());
		response.setPaymentId(payment.getId());
		response.setPaymentMode(payment.getMode());
		response.setPaymentStatus(payment.getStatus());////
		response.setAmount(payment.getAmount());
		response.setGeneratedDate(savedRecipt.getGeneratedate());
		response.setGeneratedTime(savedRecipt.getGeneratedTime());
		response.setPatientName(payment.getPatient().getName());
		response.setDoctorName(payment.getDoctor().getName());
		
		return response;
	}

}
