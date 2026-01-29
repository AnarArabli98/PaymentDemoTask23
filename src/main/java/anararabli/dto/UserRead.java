package anararabli.dto;

import anararabli.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class UserRead {
    private Long id;
    private String fullName;
    private BigDecimal amount;

    public static UserRead  toDto(User user) {
        UserRead dto = new UserRead(
                user.getId(),
                user.getFullName(),
                user.getBalance()
        );
        return dto;
    }
}
