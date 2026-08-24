package edu.fan.entities;

import java.util.List;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
@DiscriminatorValue("NURSE")
public class Nurse extends User{

	private String shift;
	
	private String department;
	
	private double experiance;
	
	@OneToMany(mappedBy = "nurse")
	private List<PatientVitals> patientVitals;

	public Nurse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Nurse(String shift, String department, double experiance, List<PatientVitals> patientVitals) {
		super();
		this.shift = shift;
		this.department = department;
		this.experiance = experiance;
		this.patientVitals = patientVitals;
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getExperiance() {
		return experiance;
	}

	public void setExperiance(double experiance) {
		this.experiance = experiance;
	}

	public List<PatientVitals> getPatientVitals() {
		return patientVitals;
	}

	public void setPatientVitals(List<PatientVitals> patientVitals) {
		this.patientVitals = patientVitals;
	}

	
	
	
	
	
	
}
