package restaurant;

import java.math.BigDecimal;

/** Gives 1 point for every full 10 units of money in a paid order. */
public class LoyaltyProgram implements OrderObserver {
    private static final BigDecimal AMOUNT_PER_POINT = BigDecimal.TEN;

    @Override
    public void onStatusChanged(Order order) {
        Validator.requireNonNull(order, "Order");
        if (order.getStatus() == OrderStatus.PAID) {
            int points = order.getTotal().divideToIntegralValue(AMOUNT_PER_POINT).intValueExact();
            order.getCustomer().addLoyaltyPoints(points);
        }
    }
}
