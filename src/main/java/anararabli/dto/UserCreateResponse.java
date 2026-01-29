package anararabli.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class UserCreateResponse {
    private Long id;
    private String fullName;
    private BigDecimal balance;

}
