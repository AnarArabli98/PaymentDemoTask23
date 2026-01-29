package anararabli.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class PaymentResponse{
    private long paymentId;
    private String status;
    private BigDecimal balance;


}
