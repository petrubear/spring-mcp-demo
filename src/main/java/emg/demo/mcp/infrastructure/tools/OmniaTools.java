package emg.demo.mcp.infrastructure.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class OmniaTools {
    @Tool(name = "transfer", description = "Transfer money from one account to another")
    public String transfer() {
        return "transfer Done";
    }

    @Tool(name = "pay", description = "Pay a bill")
    public String pay() {
        return "payment successful";
    }

    @Tool(name = "balance", description = "Show the balance of the account")
    public String balance() {
        return "the balance of the account is 1000";
    }
}
