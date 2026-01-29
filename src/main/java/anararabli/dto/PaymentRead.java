package anararabli.dto;

import anararabli.entity.Payment;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class PaymentRead {
    private Long paymentId;
    private Long userId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;

    public static PaymentRead toDto(Payment payment) {
        PaymentRead dto = new PaymentRead(
                payment.getId(),
                payment.getUser().getId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getCreated_at()
        );
//        dto.paymentId=payment.getId();
//        dto.amount=payment.getAmount();
//        dto.status=payment.getStatus();
//        dto.createdAt=payment.getCreated_at();
        return dto;

    }
}
