package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.PaymentsDto;
import java.util.List;

public interface PaymentServiceInterface {

    PaymentsDto createPayment(PaymentsDto paymentsDto);

    List<PaymentsDto> getAllPayments();

    PaymentsDto getPaymentById(Integer paymentId);

    PaymentsDto updatePayment(PaymentsDto paymentsDto);

    PaymentsDto deletePayment(Integer paymentId);
}
