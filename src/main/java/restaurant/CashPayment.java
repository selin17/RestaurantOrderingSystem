package restaurant;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CashPayment implements PaymentMethod {
    private final BigDecimal tendered;

    public CashPayment(BigDecimal tendered) {
        this.tendered = Validator.requirePositiveMoney(tendered, "Tendered cash");
    }

    @Override
    public Payment pay(BigDecimal amount, LocalDate date) {
        BigDecimal due = Validator.requirePositiveMoney(amount, "Amount");
        Validator.requireNonNull(date, "Payment date");
        if (tendered.compareTo(due) < 0) {
            throw new PaymentFailedException("Not enough cash: need " + due + ", got " + tendered);
        }
        return new Payment(due, tendered.subtract(due), date);
    }
}
