package com.kelvin.loadlab;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class LoadController {

    // Returns immediately. This is our baseline.
    @GetMapping("/fast")
    public Map<String, Object> fast() {
        return Map.of(
                "endpoint", "fast",
                "thread", Thread.currentThread().toString());
    }

    // Simulates a slow downstream call (database, external API).
    @GetMapping("/io")
    public Map<String, Object> io (@RequestParam(defaultValue = "500") long ms) throws InterruptedException{
        long safeMs = Math.min(ms, 10_000);
        long start = System.nanoTime();
        Thread.sleep(safeMs);
        long tookMs = (System.nanoTime() - start) / 1_000_000;
        return Map.of(
                "endpoint", "io",
                "requestedMs", safeMs,
                "tookMs", tookMs,
                "thread", Thread.currentThread().toString());
    }


}
