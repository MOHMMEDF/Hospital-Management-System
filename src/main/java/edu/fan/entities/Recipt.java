package edu.fan.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Recipt {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(unique = true)
	private String reciptno;
	
	private LocalDate generatedate;
	
	private LocalTime generatedTime;
	
	@OneToOne   
	private Payment payment;
	
	

	public Recipt() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Recipt(int id, String reciptno, LocalDate generatedate, LocalTime generatedTime, Payment payment) {
		super();
		this.id = id;
		this.reciptno = reciptno;
		this.generatedate = generatedate;
		this.generatedTime = generatedTime;
		this.payment = payment;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getReciptno() {
		return reciptno;
	}

	public void setReciptno(String reciptno) {
		this.reciptno = reciptno;
	}

	public LocalDate getGeneratedate() {
		return generatedate;
	}

	public void setGeneratedate(LocalDate generatedate) {
		this.generatedate = generatedate;
	}

	public LocalTime getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(LocalTime generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	
	
	
	
}
