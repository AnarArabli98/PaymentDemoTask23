package anararabli.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private Long paymentId;
    private BigDecimal amount;
    private Long userId;
}
