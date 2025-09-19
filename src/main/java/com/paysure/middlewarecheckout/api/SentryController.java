package com.paysure.middlewarecheckout.api;

import io.sentry.Sentry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class SentryController {

    @GetMapping("/error")
    public String triggerError() {
        throw new RuntimeException("Test exception for Sentry!");
    }

    @GetMapping("/capture")
    public String captureException() {
        try {
            int result = 10 / 0; // This will cause a divide-by-zero error
        } catch (Exception e) {
            Sentry.captureException(e);
        }
        return "Exception captured by Sentry!";
    }
}

