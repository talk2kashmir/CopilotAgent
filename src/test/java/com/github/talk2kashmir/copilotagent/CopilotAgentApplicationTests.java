package com.github.talk2kashmir.copilotagent;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CopilotAgentApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void healthEndpointReturnsExpectedMessage() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/health", String.class);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isEqualTo("it works!!");
    }

    @Test
    void versionEndpointReturnsExpectedMessage() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/version", String.class);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isEqualTo("Application Version is v2");
    }

    @Test
    void timeEndpointReturnsCurrentDateAndTime() {
        LocalDateTime before = LocalDateTime.now();

        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/time", String.class);

        LocalDateTime after = LocalDateTime.now();
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotBlank();

        LocalDateTime returnedTime = LocalDateTime.parse(response.getBody());
        assertThat(returnedTime).isBetween(before, after);
    }
}
