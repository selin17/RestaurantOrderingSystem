package restaurant;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Payment(BigDecimal amount, BigDecimal change, LocalDate date) {
}
