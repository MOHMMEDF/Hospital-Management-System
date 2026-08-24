package edu.fan.service;

import edu.fan.Dto.PaymentReqDto;
import edu.fan.Dto.PaymentRespDto;

public interface PaymentService {

	public PaymentRespDto makePayment(PaymentReqDto dto);
}
