package edu.fan.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class PrescriptionIteam {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String morning;
	
	private String afternoon;
	
	private String evening;
	
	//now many PrescriptionIteam for 1 Prescription
	@ManyToOne 
	Prescription prescription;
	
	//now many PrescriptionIteam for 1 medicine 
	@ManyToOne
	Medicine medicine;

	public PrescriptionIteam() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PrescriptionIteam(int id, String morning, String afternoon, String evening, Prescription prescription,
			Medicine medicine) {
		super();
		this.id = id;
		this.morning = morning;
		this.afternoon = afternoon;
		this.evening = evening;
		this.prescription = prescription;
		this.medicine = medicine;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMorning() {
		return morning;
	}

	public void setMorning(String morning) {
		this.morning = morning;
	}

	public String getAfternoon() {
		return afternoon;
	}

	public void setAfternoon(String afternoon) {
		this.afternoon = afternoon;
	}

	public String getEvening() {
		return evening;
	}

	public void setEvening(String evening) {
		this.evening = evening;
	}

	public Prescription getPrescription() {
		return prescription;
	}

	public void setPrescription(Prescription prescription) {
		this.prescription = prescription;
	}

	public Medicine getMedicine() {
		return medicine;
	}

	public void setMedicine(Medicine medicine) {
		this.medicine = medicine;
	}
	
	
	
}
