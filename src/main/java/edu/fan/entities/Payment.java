package edu.fan.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import edu.fan.enums.PaymentStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
@Entity
public class Payment  {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Enumerated(EnumType.STRING)
	private PaymentStatus status;
	
	private String mode;
	
	private LocalDate paymentdate;
	
	private LocalTime paymenttime;
	
	@ManyToOne// many bill associated to 1 Patient
	private Patient patient;
	
	//now this patient for which doctor,and for 1 doctor has many payments
	@ManyToOne
	private Doctor doctor;
	
	// and this payment for which appointment ,and 1 appoint has only 1 paymnt
	@OneToOne
	private Appointment appointment;
	
	//how much amount patient will pay
	private double amount;
	
	@OneToOne(mappedBy = "payment" ,cascade = CascadeType.ALL)
	private Recipt recipt;

	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Payment(int id, PaymentStatus status, String mode, LocalDate paymentdate, LocalTime paymenttime,
			Patient patient, Doctor doctor, Appointment appointment, double amount, Recipt recipt) {
		super();
		this.id = id;
		this.status = status;
		this.mode = mode;
		this.paymentdate = paymentdate;
		this.paymenttime = paymenttime;
		this.patient = patient;
		this.doctor = doctor;
		this.appointment = appointment;
		this.amount = amount;
		this.recipt = recipt;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public LocalDate getPaymentdate() {
		return paymentdate;
	}

	public void setPaymentdate(LocalDate paymentdate) {
		this.paymentdate = paymentdate;
	}

	public LocalTime getPaymenttime() {
		return paymenttime;
	}

	public void setPaymenttime(LocalTime paymenttime) {
		this.paymenttime = paymenttime;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Appointment getAppointment() {
		return appointment;
	}

	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Recipt getRecipt() {
		return recipt;
	}

	public void setRecipt(Recipt recipt) {
		this.recipt = recipt;
	}

	
	
}
