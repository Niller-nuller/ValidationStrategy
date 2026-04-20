package org.example.validationstrategy.validation;

public interface ValidationStrategy {
    ValidationType getValidationType();
    void validate(Object object);
}
