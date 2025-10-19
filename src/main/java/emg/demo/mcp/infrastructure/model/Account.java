package emg.demo.mcp.infrastructure.model;

import java.math.BigDecimal;

public record Account(
        String accountNumber,
        String accountName,
        BigDecimal balance) {
    public static Account of(String accountNumber, String accountName, BigDecimal balance) {
        return new Account(accountNumber, accountName, balance);
    }
}
