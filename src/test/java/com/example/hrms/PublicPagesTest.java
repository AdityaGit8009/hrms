package com.example.hrms;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PublicPagesTest {
    @LocalServerPort
    int port;

    @Test
    void visitorsCanReadThePublicCareersPages() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        for (String path : new String[] {"/", "/jobs", "/joinus"}) {
            URI uri = URI.create("http://127.0.0.1:" + port + path);
            HttpResponse<String> response = client.send(HttpRequest.newBuilder(uri).GET().build(),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(200, response.statusCode(), path);
            assertTrue(response.headers().firstValue("content-type").orElse("").contains("text/html"), path);
            if (path.equals("/joinus")) {
                assertTrue(response.body().contains("Frequently Asked Questions"));
                assertTrue(response.body().contains("How do I apply?"));
            }
        }
    }
}
