package restaurant;

import java.math.BigDecimal;

final class Validator {
    private Validator() {
    }

    static <T> T requireNonNull(T value, String field) {
        if (value == null) {
            throw new InvalidInputException(field + " is required");
        }
        return value;
    }

    static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new InvalidInputException(field + " must not be blank");
        }
        return value.trim();
    }

    static BigDecimal requirePositiveMoney(BigDecimal value, String field) {
        requireNonNull(value, field);
        if (value.signum() <= 0) {
            throw new InvalidInputException(field + " must be positive");
        }
        if (value.stripTrailingZeros().scale() > 2) {
            throw new InvalidInputException(field + " can have at most 2 decimal places");
        }
        return value.setScale(2);
    }
}
