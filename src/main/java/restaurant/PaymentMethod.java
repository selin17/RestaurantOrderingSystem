package restaurant;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface PaymentMethod {
    /** Collects the amount, or throws a RestaurantException without changing anything. */
    Payment pay(BigDecimal amount, LocalDate date);
}
