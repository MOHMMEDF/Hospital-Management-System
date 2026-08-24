package edu.fan.entities;

import java.util.List;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
@Entity
@DiscriminatorValue("DOCTOR")
public class Doctor extends User{
	
	private String qualification;
	
	private String specialization;
	
	private double experiance;
	
	private double consultationfees;
	
	// if doctor want to see its all payments then we need payment obj
	@OneToMany(mappedBy = "doctor")
	private List<Payment> payments;
	
	
	@OneToMany(mappedBy = "doctor")
	private List<Appointment> appointments; // 1 doctor has many appointments he check many appointment
	
	@OneToMany(mappedBy = "doctor")
	private List<Prescription> prescriptions;// 1 doctor can write many prescription

	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Doctor(String qualification, String specialization, double experiance, double consultationfees,
			List<Payment> payments, List<Appointment> appointments, List<Prescription> prescriptions) {
		super();
		this.qualification = qualification;
		this.specialization = specialization;
		this.experiance = experiance;
		this.consultationfees = consultationfees;
		this.payments = payments;
		this.appointments = appointments;
		this.prescriptions = prescriptions;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public double getExperiance() {
		return experiance;
	}

	public void setExperiance(double experiance) {
		this.experiance = experiance;
	}

	public double getConsultationfees() {
		return consultationfees;
	}

	public void setConsultationfees(double consultationfees) {
		this.consultationfees = consultationfees;
	}

	public List<Payment> getPayments() {
		return payments;
	}

	public void setPayments(List<Payment> payments) {
		this.payments = payments;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}

	public void setPrescriptions(List<Prescription> prescriptions) {
		this.prescriptions = prescriptions;
	}

	
	
	
}
