package emg.demo.mcp.infrastructure.model.response;

import emg.demo.mcp.infrastructure.model.Payment;

public record PaymentResponse(Payment payment, String message) {
    public static PaymentResponse of(Payment payment, String message) {
        return new PaymentResponse(payment, message);
    }

}
