package Login.banking.exception;

import Login.banking.dto.AccountDto;

import java.time.LocalDateTime;

public record ErrorDetails(LocalDateTime timestamp,
                           String message,
                           String details,
                           String errorCode) {
}
