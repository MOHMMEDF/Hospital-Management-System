package edu.fan.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Prescription {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String diagnosis;
	
	private String notes;
	
	private LocalDate date;
	
	// this prescription who write so 1 prescription write 1 doctor
	
	@ManyToOne 
	private Doctor doctor;
	
	@OneToOne
	private Appointment appointment;    // 1 prescription for 1 appointment
	
	@ManyToOne        // many prescription for 1 patient
	private Patient patient;
	
	@OneToMany(mappedBy = "prescription",cascade = CascadeType.ALL)
	private List<PrescriptionIteam> prescriptionIteams; // 1 apointmt has many prescription.

	public Prescription() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Prescription(int id, String diagnosis, String notes, LocalDate date, Doctor doctor, Appointment appointment,
			Patient patient, List<PrescriptionIteam> prescriptionIteams) {
		super();
		this.id = id;
		this.diagnosis = diagnosis;
		this.notes = notes;
		this.date = date;
		this.doctor = doctor;
		this.appointment = appointment;
		this.patient = patient;
		this.prescriptionIteams = prescriptionIteams;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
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

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public List<PrescriptionIteam> getPrescriptionIteams() {
		return prescriptionIteams;
	}

	public void setPrescriptionIteams(List<PrescriptionIteam> prescriptionIteams) {
		this.prescriptionIteams = prescriptionIteams;
	}
	
	
	
	
}
