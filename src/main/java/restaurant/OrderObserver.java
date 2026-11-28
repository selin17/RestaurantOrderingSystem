package restaurant;

public interface OrderObserver {
    void onStatusChanged(Order order);
}
