package edu.fan.Dto;

public class PatientRespDto extends UserRespDto{


	private String bloodgroup;
	
	private String gender;
	
	private int age;
	
	private String address;

	public String getBloodgroup() {
		return bloodgroup;
	}

	public void setBloodGroup(String bloodgroup) {
		this.bloodgroup = bloodgroup;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
}
