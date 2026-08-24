package edu.fan.Dto;

public class NurseRespDto extends UserRespDto{


	private String shift;
	
	private String department;
	
	private double experiance;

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
	
	
	
}
