package restaurant;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Order {
    private final int id;
    private final Customer customer;
    private final Menu menu;
    private final Map<String, OrderLine> lines = new LinkedHashMap<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private OrderStatus status = OrderStatus.OPEN;

    public Order(int id, Customer customer, Menu menu) {
        if (id <= 0) {
            throw new InvalidInputException("Order id must be positive");
        }
        this.id = id;
        this.customer = Validator.requireNonNull(customer, "Customer");
        this.menu = Validator.requireNonNull(menu, "Menu");
    }

    public void addObserver(OrderObserver observer) {
        Validator.requireNonNull(observer, "Observer");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void addItem(String itemName, int quantity) {
        requireOpen();
        MenuItem item = menu.findItem(itemName);
        OrderLine added = new OrderLine(item, quantity);
        lines.merge(item.getName(), added,
                (old, extra) -> new OrderLine(item, old.quantity() + extra.quantity()));
    }

    /** Removes the whole line of the item, whatever its quantity is. */
    public void removeItem(String itemName) {
        requireOpen();
        String key = Validator.requireText(itemName, "Item name");
        if (lines.remove(key) == null) {
            throw new ItemNotFoundException("Item is not in the order: " + key);
        }
    }

    public BigDecimal getTotal() {
        return lines.values().stream()
                .map(OrderLine::getSubtotal)
                .reduce(BigDecimal.ZERO.setScale(2), BigDecimal::add);
    }

    public Payment pay(PaymentMethod method, LocalDate date) {
        requireOpen();
        Validator.requireNonNull(method, "Payment method");
        Validator.requireNonNull(date, "Payment date");
        if (lines.isEmpty()) {
            throw new EmptyOrderException("Cannot pay an empty order");
        }
        Payment payment = method.pay(getTotal(), date);
        changeStatus(OrderStatus.PAID);
        return payment;
    }

    public void cancel() {
        requireOpen();
        changeStatus(OrderStatus.CANCELLED);
    }

    private void requireOpen() {
        if (status != OrderStatus.OPEN) {
            throw new InvalidOrderStateException("Order " + id + " is already " + status);
        }
    }

    private void changeStatus(OrderStatus newStatus) {
        status = newStatus;
        observers.forEach(observer -> observer.onStatusChanged(this));
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderLine> getLines() {
        return List.copyOf(lines.values());
    }
}
