package emg.demo.mcp.infrastructure.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Payment(Account account,
        String serviceProvider,
        BigDecimal amount,
        LocalDateTime paymentDate) {
    public static Payment of(Account account, String serviceProvider, BigDecimal amount, LocalDateTime paymentDate) {
        return new Payment(account, serviceProvider, amount, paymentDate);
    }
}
