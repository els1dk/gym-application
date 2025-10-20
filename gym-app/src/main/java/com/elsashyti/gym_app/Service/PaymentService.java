package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.PaymentsDto;
import com.elsashyti.gym_app.Entity.Payments;
import com.elsashyti.gym_app.Mapper.MapperInterface.PaymentsMapperInterface;
import com.elsashyti.gym_app.Repository.PaymentRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.PaymentServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService implements PaymentServiceInterface {

    @Autowired
    private PaymentsMapperInterface mapper;

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public PaymentsDto createPayment(PaymentsDto paymentsDto) {
        Payments payment = mapper.toEntity(paymentsDto);
        return mapper.toDto(paymentRepository.save(payment));
    }

    @Override
    public List<PaymentsDto> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public PaymentsDto getPaymentById(Integer paymentId) {
        return paymentRepository.findById(paymentId)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public PaymentsDto updatePayment(PaymentsDto paymentsDto) {
        return mapper.toDto(paymentRepository.save(mapper.toEntity(paymentsDto)));
    }

    @Override
    public PaymentsDto deletePayment(Integer paymentId) {
        PaymentsDto deletedPayment = getPaymentById(paymentId);
        paymentRepository.deleteById(paymentId);
        return deletedPayment;
    }
}
