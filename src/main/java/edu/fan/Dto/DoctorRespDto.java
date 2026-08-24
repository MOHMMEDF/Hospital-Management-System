package edu.fan.Dto;

public class DoctorRespDto extends UserRespDto{

	private String qualification;

	private String specialization;
	
	private double experiance;
	
	private double consultationfees;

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

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	
	
}
