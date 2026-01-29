package anararabli.service;

import anararabli.dto.PaymentRead;
import anararabli.dto.PaymentRequest;
import anararabli.dto.PaymentResponse;
import anararabli.entity.Payment;

import java.util.List;

public interface PaymentService {
    PaymentResponse createPayment(PaymentRequest paymentRequest);
    List<PaymentRead> getAllPayments();
    List<PaymentRead> getPaymentsByUserId(Long userId);
    PaymentRead getPaymentById(Long paymenId);
}
