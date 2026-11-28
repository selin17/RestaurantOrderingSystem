package restaurant;

public class InvalidOrderStateException extends RestaurantException {
    public InvalidOrderStateException(String message) {
        super(message);
    }
}
