package play.with.springai.HelloWorld;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class HelloWorldTools {

    private static final Logger log = LoggerFactory.getLogger(HelloWorldTools.class);

    @McpTool(name = "greetings", description = "Says hello world")
    public String getGreetings() {
        return "Hello World";
    }

    @McpTool(name = "greetings-with-name", description = "Says with provided name")
    public String getGreetingsWithName(@McpToolParam String name) {
        return "Hello " + name;
    }
}
