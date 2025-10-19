package emg.demo.mcp.infrastructure.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transfer(Account fromAccount,
        Account toAccount,
        BigDecimal amount,
        LocalDateTime transferDate) {
    public static Transfer of(Account fromAccount, Account toAccount, BigDecimal amount, LocalDateTime transferDate) {
        return new Transfer(fromAccount, toAccount, amount, transferDate);
    }
}
