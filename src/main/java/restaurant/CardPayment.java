package restaurant;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CardPayment implements PaymentMethod {
    private final LocalDate expiryDate;
    private BigDecimal availableLimit;

    public CardPayment(BigDecimal availableLimit, LocalDate expiryDate) {
        this.availableLimit = Validator.requirePositiveMoney(availableLimit, "Card limit");
        this.expiryDate = Validator.requireNonNull(expiryDate, "Expiry date");
    }

    @Override
    public Payment pay(BigDecimal amount, LocalDate date) {
        BigDecimal due = Validator.requirePositiveMoney(amount, "Amount");
        Validator.requireNonNull(date, "Payment date");
        if (date.isAfter(expiryDate)) {
            throw new PaymentFailedException("Card expired on " + expiryDate);
        }
        if (availableLimit.compareTo(due) < 0) {
            throw new PaymentFailedException("Card limit is not enough for " + due);
        }
        availableLimit = availableLimit.subtract(due);
        return new Payment(due, BigDecimal.ZERO.setScale(2), date);
    }

    public BigDecimal getAvailableLimit() {
        return availableLimit;
    }
}
