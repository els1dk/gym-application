package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.PaymentsDto;
import com.elsashyti.gym_app.Service.ServiceInterface.PaymentServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/payments")
public class PaymentController {

    @Autowired
    private PaymentServiceInterface paymentServiceInterface;

    @GetMapping
    public List<PaymentsDto> getAllPayments() {
        return paymentServiceInterface.getAllPayments();
    }

    @GetMapping("/getPaymentById/{id}")
    public PaymentsDto getPaymentById(@PathVariable("id") Integer paymentId) {
        return paymentServiceInterface.getPaymentById(paymentId);
    }

    @PostMapping("/createPayment")
    public PaymentsDto createPayment(@Validated @RequestBody PaymentsDto paymentsDto) {
        return paymentServiceInterface.createPayment(paymentsDto);
    }

    @PatchMapping("/updatePayment/{id}")
    public PaymentsDto updatePayment(@PathVariable("id")@RequestBody PaymentsDto paymentsDto) {

        return paymentServiceInterface.updatePayment(paymentsDto);
    }

    @DeleteMapping("/deletePayment/{id}")
    public PaymentsDto deletePayment(@PathVariable("id") Integer paymentId) {
        return paymentServiceInterface.deletePayment(paymentId);
    }
}
