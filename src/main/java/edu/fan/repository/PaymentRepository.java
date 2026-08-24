package edu.fan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.Appointment;
import edu.fan.entities.Payment;
import edu.fan.enums.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{

	// create method  patient so check payment by appointment so that payment not be duplicate.
	public Optional<Payment> findByAppointment(Appointment appointment);
	
	// now patient can see its all payment history 
	public List<Payment> findByPatientId(int patientId);
	
	// now patient can see its Payment by  Status
	public Payment findByPatientIdAndStatus (int patientId,PaymentStatus paymentStatus);
}

