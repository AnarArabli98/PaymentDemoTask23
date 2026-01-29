package anararabli.service.impl;


import anararabli.dto.PaymentRead;
import anararabli.dto.PaymentRequest;
import anararabli.dto.PaymentResponse;
import anararabli.entity.Payment;
import anararabli.entity.User;
import anararabli.exception.InsufficientBalanceException;
import anararabli.exception.PaymentNotFoundException;
import anararabli.exception.UserNotFoundException;
import anararabli.repository.PaymentRepository;
import anararabli.repository.UserRepository;
import anararabli.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    @Override
    public PaymentResponse createPayment(PaymentRequest paymentRequest) {
//        User user = userRepository.findById(paymentRequest.getUserId())
//                .orElseThrow(()-> new UserNotFoundException(paymentRequest.getPaymentId()));
        User user = userRepository.findById(paymentRequest.getUserId())
                .orElseThrow(() -> new UserNotFoundException(paymentRequest.getUserId()));

        if(user.getBalance().compareTo(paymentRequest.getAmount())<0){
            throw new InsufficientBalanceException();
        }

        BigDecimal newbalance = user.getBalance().subtract(paymentRequest.getAmount());
        user.setBalance(newbalance);



        Payment payment = new Payment();
        payment.setUser(user);
        payment.setAmount(paymentRequest.getAmount());
        payment.setStatus("PENDING");
        payment.setCreated_at(LocalDateTime.now());
        payment.setId(paymentRequest.getPaymentId());

        Payment savedpayment = paymentRepository.save(payment);

        return new PaymentResponse(savedpayment.getId()
                ,"SUCCESS"
                ,newbalance);


//        Long paymentId = paymentRepository.save(payment);
//
//        BigDecimal newBalance = user.getBalance().subtract(payment.getAmount());
//
//        // 4. Balans mənfidirsə → RUNTIME EXCEPTION
//        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
//            throw new InsufficientBalanceException();
//        }
//        // 5. User balansı update olunur
//        userRepository.updateBalance(user.getId(), newBalance);
//
//        // 6 Payment Success olur
//        paymentRepository.updateStatus(paymentId);
//
//        return new PaymentResponse(paymentId,"SUCSESS",newBalance);


    }

    @Override
    public List<PaymentRead> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(PaymentRead::toDto)
                .toList();
    }

    @Override
    public List<PaymentRead> getPaymentsByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw  new UserNotFoundException(userId);
        }
        return paymentRepository.findByUserId(userId)
                .stream()
                .map(PaymentRead::toDto)
                .toList();
    }

    @Override
    public PaymentRead getPaymentById(Long paymenId) {
        return paymentRepository.findById(paymenId)
                .map(PaymentRead::toDto)
                .orElseThrow(() -> new PaymentNotFoundException());
    }
}
