package org.example.validationstrategy.validation;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ValidationService {

    private final Map<ValidationType, ValidationStrategy> validatorMap;

    public ValidationService(List<ValidationStrategy> validators) {
        this.validatorMap = validators.stream()
                .collect(Collectors.toMap(
                        ValidationStrategy::getValidationType,
                        validation -> validation
                ));
    }
    public void validate(ValidationType type, Object object) {
        ValidationStrategy validator = validatorMap.get(type);
        if (validator == null) {
            throw new ValidationException("No validator found for type: " + type);
        }
        validator.validate(object);
    }
}
