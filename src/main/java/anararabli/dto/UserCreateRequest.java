package anararabli.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserCreateRequest {
    private String fullName;
    private BigDecimal balance;
}
