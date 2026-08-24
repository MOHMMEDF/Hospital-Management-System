package edu.fan.Dto;

import java.time.LocalDate;
import java.util.List;

public class PrescriptionReqDto {

	private Integer appointmentId;
	
	private String diagnosis;
	
	private String notes;
	
	private LocalDate prescriptionDate;
	
	private List<PrescriptionIteamReqDto> medicines;

	public Integer getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(Integer appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public List<PrescriptionIteamReqDto> getMedicines() {
		return medicines;
	}

	public void setMedicines(List<PrescriptionIteamReqDto> medicines) {
		this.medicines = medicines;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public LocalDate getPrescriptionDate() {
		return prescriptionDate;
	}

	public void setPrescriptionDate(LocalDate prescriptionDate) {
		this.prescriptionDate = prescriptionDate;
	}

	
	
	
	
	
	
}
