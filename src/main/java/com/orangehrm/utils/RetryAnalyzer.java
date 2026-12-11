package com.orangehrm.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.concurrent.atomic.AtomicInteger;

/** Retries a failed test up to 2 times, so a browser hiccup does not fail the run. */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger log = LogManager.getLogger(RetryAnalyzer.class);
    private static final int MAX_RETRY = 2;

    private final AtomicInteger attempts = new AtomicInteger(0);

    @Override
    public boolean retry(ITestResult result) {
        if (attempts.get() < MAX_RETRY) {
            attempts.incrementAndGet();
            log.warn("Retrying '{}' - attempt {}/{} on thread {}", result.getName(),
                    attempts.get(), MAX_RETRY, Thread.currentThread().getName());
            return true;
        }
        return false;
    }
}
