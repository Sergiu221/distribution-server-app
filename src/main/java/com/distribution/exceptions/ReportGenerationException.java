package com.distribution.exceptions;

/**
 * A PDF report could not be generated. Unchecked so the real cause reaches the
 * caller instead of a {@code null} file and an unrelated NullPointerException.
 */
public class ReportGenerationException extends RuntimeException {
    public ReportGenerationException(String message, Throwable cause) {
        super(message, cause);
    }
}
