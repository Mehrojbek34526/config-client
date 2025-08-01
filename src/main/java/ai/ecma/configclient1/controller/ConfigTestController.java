package ai.ecma.configclient1.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RefreshScope // Bu annotatsiya konfiguratsiyani dinamik yangilash imkonini beradi
public class ConfigTestController {

    @Value("${greeting.message}")
    private String greetingMessage;

    @Value("${common.message}")
    private String commonMessage;

    @GetMapping("/config")
    public Map<String, String> getConfig() {
        return Map.of(
            "greetingMessage", greetingMessage,
            "commonMessage", commonMessage
        );
    }
}