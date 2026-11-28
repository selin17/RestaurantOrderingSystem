package restaurant;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SalesLedger implements OrderObserver {
    private final List<Order> paidOrders = new ArrayList<>();

    @Override
    public void onStatusChanged(Order order) {
        Validator.requireNonNull(order, "Order");
        if (order.getStatus() == OrderStatus.PAID && !paidOrders.contains(order)) {
            paidOrders.add(order);
        }
    }

    public BigDecimal getTotalRevenue() {
        return paidOrders.stream()
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO.setScale(2), BigDecimal::add);
    }

    public List<Order> getPaidOrders() {
        return List.copyOf(paidOrders);
    }
}
