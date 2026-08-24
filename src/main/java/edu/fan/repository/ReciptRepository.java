package edu.fan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Recipt;

public interface ReciptRepository extends JpaRepository<Recipt, Integer>{

	// patient can see/download its recipt ,so patient will see its recipt by 
	// PaymentId
	
	public Optional<Recipt> findByPaymentId(int paymentId);
	
	// now patient can see its all Recipt by 
	public List<Recipt> findByPaymentPatientId (int patientId);
	
	
	
}
