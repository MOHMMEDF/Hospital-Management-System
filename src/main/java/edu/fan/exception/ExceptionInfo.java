package edu.fan.exception;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"status","message","exceptionTime"})
public class ExceptionInfo {

	private Integer status;
	private String message;
	private LocalTime exceptionTime;
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalTime getExceptionTime() {
		return exceptionTime;
	}
	public void setExceptionTime(LocalTime exceptionTime) {
		this.exceptionTime = exceptionTime;
	} 
	
	
}
