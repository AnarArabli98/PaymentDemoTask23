package anararabli.controller;

import anararabli.dto.PaymentRead;
import anararabli.dto.PaymentRequest;
import anararabli.dto.PaymentResponse;
import anararabli.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentRequest paymentRequest) {
        PaymentResponse paymentResponse = paymentService.createPayment(paymentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentResponse);
    }
    @GetMapping
    public ResponseEntity<List<PaymentRead>> findAll() {
        List<PaymentRead> paymentReads = paymentService.getAllPayments();
        return ResponseEntity.ok(paymentReads);
    }
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<PaymentRead>> getPaymentsByUserId(@PathVariable Long userId) {
        List<PaymentRead> paymentReads = paymentService.getPaymentsByUserId(userId);
        return ResponseEntity.ok(paymentReads);
    }
}
