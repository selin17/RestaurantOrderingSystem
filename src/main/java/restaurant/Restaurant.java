package restaurant;

import java.util.List;

public class Restaurant {
    private final Menu menu;
    private final List<OrderObserver> observers;
    private int nextOrderId = 1;

    public Restaurant(Menu menu, List<OrderObserver> observers) {
        this.menu = Validator.requireNonNull(menu, "Menu");
        Validator.requireNonNull(observers, "Observers");
        observers.forEach(observer -> Validator.requireNonNull(observer, "Observer"));
        this.observers = List.copyOf(observers);
    }

    public List<MenuItem> getMenu() {
        return menu.getItems();
    }

    public Order createOrder(Customer customer) {
        Order order = new Order(nextOrderId, customer, menu);
        observers.forEach(order::addObserver);
        nextOrderId++;
        return order;
    }
}
