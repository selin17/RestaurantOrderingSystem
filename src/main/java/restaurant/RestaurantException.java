package restaurant;

public abstract class RestaurantException extends RuntimeException {
    protected RestaurantException(String message) {
        super(message);
    }
}
