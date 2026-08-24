package edu.fan.service;

import edu.fan.Dto.ReciptRespDto;

public interface ReciptService {

	//generate a recipt by hospital
	public abstract ReciptRespDto generateRecipt(int paymentId);
}
