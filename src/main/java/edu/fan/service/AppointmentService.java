package edu.fan.service;

import edu.fan.Dto.AppointmentReqDto;
import edu.fan.Dto.AppointmentRespDto;

public interface AppointmentService {

	public AppointmentRespDto saveAppointment(AppointmentReqDto appointmentReqDto);
}
