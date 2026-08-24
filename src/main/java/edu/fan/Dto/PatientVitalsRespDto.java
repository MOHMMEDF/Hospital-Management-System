package edu.fan.Dto;

public class PatientVitalsRespDto {

	private int appointmentId;
	
	private int PatientId;
	
	private int NurseId;
	
	private double sugar;
	
	private double weight;
	
	private double bp;

	public int getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(int appointmentId) {
		this.appointmentId = appointmentId;
	}

	public int getPatientId() {
		return PatientId;
	}

	public void setPatientId(int patientId) {
		PatientId = patientId;
	}

	public int getNurseId() {
		return NurseId;
	}

	public void setNurseId(int nurseId) {
		NurseId = nurseId;
	}

	public double getSugar() {
		return sugar;
	}

	public void setSugar(double sugar) {
		this.sugar = sugar;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getBp() {
		return bp;
	}

	public void setBp(double bp) {
		this.bp = bp;
	}
	
	
	
	
}
