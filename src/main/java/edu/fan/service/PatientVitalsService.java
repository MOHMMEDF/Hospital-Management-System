package edu.fan.service;

import edu.fan.Dto.PatientVitalsReqDto;
import edu.fan.Dto.PatientVitalsRespDto;

public interface PatientVitalsService {

	public abstract PatientVitalsRespDto savePatientVitals(PatientVitalsReqDto Dto);
}
