package emg.demo.mcp.infrastructure.model.response;

import emg.demo.mcp.infrastructure.model.Transfer;

public record TransferResponse(Transfer transfer, String message) {
    public static TransferResponse of(Transfer transfer, String message) {
        return new TransferResponse(transfer, message);
    }
}
