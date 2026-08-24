package edu.fan.Dto;

import java.time.LocalDate;
import java.util.List;

public class PrescriptionRespDto {

	private int appointmentId;
	
	private int prescriptionId;
	
	private String doctorName;
	
	private String patientName;
	
	private String diagnosis;
	
	private String notes;
	
	private LocalDate prescriptionDate;
	
	private List<PrescriptionIteamRespDto> medicines;

	public int getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(int appointmentId) {
		this.appointmentId = appointmentId;
	}

	public int getPrescriptionId() {
		return prescriptionId;
	}

	public void setPrescriptionId(int prescriptionId) {
		this.prescriptionId = prescriptionId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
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

	public LocalDate getPrescriptionDate() {
		return prescriptionDate;
	}

	public void setPrescriptionDate(LocalDate prescriptionDate) {
		this.prescriptionDate = prescriptionDate;
	}

	public List<PrescriptionIteamRespDto> getMedicines() {
		return medicines;
	}

	public void setMedicines(List<PrescriptionIteamRespDto> medicines) {
		this.medicines = medicines;
	}

	
	
	
	

}
