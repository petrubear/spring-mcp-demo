package emg.demo.mcp.infrastructure.tools;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import emg.demo.mcp.infrastructure.model.Account;
import emg.demo.mcp.infrastructure.model.Payment;
import emg.demo.mcp.infrastructure.model.Transfer;
import emg.demo.mcp.infrastructure.model.response.BalanceResponse;
import emg.demo.mcp.infrastructure.model.response.PaymentResponse;
import emg.demo.mcp.infrastructure.model.response.TransferResponse;

@Service
public class OmniaTools {
    @Tool(name = "transfer", description = "Transfer money from one account to another")
    public TransferResponse transfer(BigDecimal amount, String toDestination) {
        return TransferResponse.of(
                Transfer.of(
                        Account.of("1234567890", "John Doe", new BigDecimal("1000")),
                        Account.of("0981274567", toDestination, new BigDecimal("1000")),
                        amount,
                        LocalDateTime.now()),
                "transfer successful");
    }

    @Tool(name = "pay", description = "Pay a bill")
    public PaymentResponse pay() {
        return PaymentResponse.of(
                Payment.of(
                        Account.of("1234567890", "John Doe", new BigDecimal("1000")),
                        "Electricity",
                        new BigDecimal("100"), LocalDateTime.now()),
                "payment successful");
    }

    @Tool(name = "balance", description = "Show the balance of the account")
    public BalanceResponse balance() {
        return BalanceResponse.of(
                Account.of("1234567890", "John Doe", new BigDecimal("1000")));
    }
}
