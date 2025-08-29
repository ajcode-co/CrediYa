package co.com.bancolombia.api.exception;

import java.util.List;
import java.util.Map;

import co.com.bancolombia.api.dto.ValidationErrorResponse;

public class ValidationException extends RuntimeException{
    private final ValidationErrorResponse errors;

    public ValidationException(Map<String, List<String>> fieldErrors) {
        super("Validation failed");
        this.errors = new ValidationErrorResponse(
                List.of(fieldErrors)
        );
    }

    public ValidationErrorResponse getErrors() {
        return errors;
    }
}