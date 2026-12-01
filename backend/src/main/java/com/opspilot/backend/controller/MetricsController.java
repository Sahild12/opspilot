package com.opspilot.backend.controller;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.opspilot.backend.service.ErrorCounter;

@RestController
@RequestMapping("/api/metrics")
public class MetricsController {

    private final ErrorCounter counter;

    public MetricsController(ErrorCounter counter) {
        this.counter = counter;
    }

    public record Point(long minute, long errors) {}

    /** Errors per minute for the last N minutes, oldest first. */
    @GetMapping("/errors")
    public List<Point> errors(@RequestParam(defaultValue = "service-name-here") String service,
                              @RequestParam(defaultValue = "30") int minutes) {
        long current = ErrorCounter.minuteBucket(Instant.now());
        List<Point> points = new ArrayList<>();
        for (long m = current - minutes + 1; m <= current; m++) {
            points.add(new Point(m * 60, counter.count(service, m)));
        }
        return points;
    }
}