package com.example.assignment.common.exceptions;

public class DailyLimitExceedException extends RuntimeException {
    public DailyLimitExceedException(String message) {
        super(message);
    }
}