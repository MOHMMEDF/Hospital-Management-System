package edu.fan.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import edu.fan.enums.AppointmentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private LocalDate appointmentdate;
	
	private LocalTime appointmenttime;
	
	@Enumerated(EnumType.STRING)
	private AppointmentStatus status;
	
	//now for this appointment has Payment,1 appointment has only 1 payment.
	@OneToOne(mappedBy = "appointment")
	private Payment payment;
	
	
	// appointment for which patient so 1 appointmnt for 1 patient so ... Patient single obj
	
	@ManyToOne
	private Patient patient;//bcz 1 appointmnt only for 1 patient ,e.g appoinmnt id 101 is only for 1 pati.
	
	// appointment book kartey waqt like appointmnt kis doctor ka book kiya so Doctor obj
	
	@ManyToOne
	private Doctor doctor;// 1 doctor can check 1 appointment ,e.g appoint id 101 not check many doctor
	
	// like that 1 doctor can check may appointments Not just appintmnt id 101 
	
	// now for 1 appointmnt e.g appoinymnt id 101 for that => doctor write prescription ,so
	// for 1 appointmnt => 1 prescription doctor write ,so single obj of prescription;
	
	@OneToOne(mappedBy = "appointment",fetch = FetchType.LAZY)
	private Prescription prescription; // for 1 appointmnt has 1 prescription 
	
	@OneToOne(mappedBy = "appointment")
	private PatientVitals patientVitals;  // for 1 appointmnt has 1 patientVitals.

	
	public Appointment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Appointment(int id, LocalDate appointmentdate, LocalTime appointmenttime, AppointmentStatus status,
			Payment payment, Patient patient, Doctor doctor, Prescription prescription, PatientVitals patientVitals) {
		super();
		this.id = id;
		this.appointmentdate = appointmentdate;
		this.appointmenttime = appointmenttime;
		this.status = status;
		this.payment = payment;
		this.patient = patient;
		this.doctor = doctor;
		this.prescription = prescription;
		this.patientVitals = patientVitals;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getAppointmentdate() {
		return appointmentdate;
	}

	public void setAppointmentdate(LocalDate appointmentdate) {
		this.appointmentdate = appointmentdate;
	}

	public LocalTime getAppointmenttime() {
		return appointmenttime;
	}

	public void setAppointmenttime(LocalTime appointmenttime) {
		this.appointmenttime = appointmenttime;
	}

	public AppointmentStatus getStatus() {
		return status;
	}

	public void setStatus(AppointmentStatus status) {
		this.status = status;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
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

	public Prescription getPrescription() {
		return prescription;
	}

	public void setPrescription(Prescription prescription) {
		this.prescription = prescription;
	}

	public PatientVitals getPatientVitals() {
		return patientVitals;
	}

	public void setPatientVitals(PatientVitals patientVitals) {
		this.patientVitals = patientVitals;
	}

	
	
	
	
	
	
}
