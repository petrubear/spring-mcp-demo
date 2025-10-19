package emg.demo.mcp;

import java.util.List;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import emg.demo.mcp.infrastructure.tools.OmniaTools;

@SpringBootApplication
public class McpDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpDemoApplication.class, args);
	}

	@Bean
	public List<ToolCallback> tools(OmniaTools omniaTools) {
		return List.of(ToolCallbacks.from(omniaTools));
	}

}
