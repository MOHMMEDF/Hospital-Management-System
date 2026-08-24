package edu.fan.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class PatientVitals {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private double bp;
	
	private double weight;
	
	private double sugar;
	
	@ManyToOne      // many vitals associated for 1 nurse ,i.e 1 nurse check many vitals  
	private Nurse nurse;
	
	@ManyToOne              // many vitals for 1 patient
	private Patient patient;
	
	@OneToOne
	private Appointment appointment;

	public PatientVitals() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PatientVitals(int id, double bp, double weight, double sugar, Nurse nurse, Patient patient,
			Appointment appointment) {
		super();
		this.id = id;
		this.bp = bp;
		this.weight = weight;
		this.sugar = sugar;
		this.nurse = nurse;
		this.patient = patient;
		this.appointment = appointment;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getBp() {
		return bp;
	}

	public void setBp(double bp) {
		this.bp = bp;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getSugar() {
		return sugar;
	}

	public void setSugar(double sugar) {
		this.sugar = sugar;
	}

	public Nurse getNurse() {
		return nurse;
	}

	public void setNurse(Nurse nurse) {
		this.nurse = nurse;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Appointment getAppointment() {
		return appointment;
	}

	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	
	
}
