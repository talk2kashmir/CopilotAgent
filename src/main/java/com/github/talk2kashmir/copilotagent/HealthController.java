package com.github.talk2kashmir.copilotagent;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "it works!!";
    }

    @GetMapping("/version")
    public String version() {
        return "Application Version is v2";
    }
}
