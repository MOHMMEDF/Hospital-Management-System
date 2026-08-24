package edu.fan.Dto;

import java.time.LocalDate;
import java.time.LocalTime;

import edu.fan.enums.PaymentStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class ReciptRespDto {

	private int reciptId;
	
	private String reciptNo;
	
	private LocalDate generatedDate;
	
	private LocalTime generatedTime;
	
	private int paymentId;
	
	private double amount;
	
	private String patientName;
	
	private String doctorName;
	
	private String paymentMode;
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;
	public int getReciptId() {
		return reciptId;
	}
	public void setReciptId(int reciptId) {
		this.reciptId = reciptId;
	}
	public String getReciptNo() {
		return reciptNo;
	}
	public void setReciptNo(String reciptNo) {
		this.reciptNo = reciptNo;
	}
	public LocalDate getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(LocalDate generatedDate) {
		this.generatedDate = generatedDate;
	}
	public LocalTime getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(LocalTime generatedTime) {
		this.generatedTime = generatedTime;
	}
	public int getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	
	
	
}
