package edu.fan.Dto;

public class DoctorReqDto extends UserReqDto {

	
	private String specialization;
	
	private double experiance;
	
	private String qualification;
	
	private double consultationfees;

	
	
	
	public DoctorReqDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DoctorReqDto(String specialization, double experiance, double consultationfees) {
		super();
		this.specialization = specialization;
		this.experiance = experiance;
		this.consultationfees = consultationfees;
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

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	
	
	
}
