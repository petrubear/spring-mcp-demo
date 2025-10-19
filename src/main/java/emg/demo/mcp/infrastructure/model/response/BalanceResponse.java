package emg.demo.mcp.infrastructure.model.response;

import emg.demo.mcp.infrastructure.model.Account;

public record BalanceResponse(Account account) {
    public static BalanceResponse of(Account account) {
        return new BalanceResponse(account);
    }
}
