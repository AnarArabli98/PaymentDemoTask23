package anararabli.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class ErrorResponse {
    private int errorCode;
    private String message;
    private LocalDateTime timestamp =  LocalDateTime.now();


    public ErrorResponse(int value, String message) {
    }
}
