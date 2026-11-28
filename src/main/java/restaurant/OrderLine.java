package restaurant;

import java.math.BigDecimal;

public record OrderLine(MenuItem item, int quantity) {
    public OrderLine {
        Validator.requireNonNull(item, "Menu item");
        if (quantity <= 0) {
            throw new InvalidInputException("Quantity must be positive");
        }
    }

    public BigDecimal getSubtotal() {
        return item.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
