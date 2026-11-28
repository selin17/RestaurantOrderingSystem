package restaurant;

public class Customer {
    private final String name;
    private int loyaltyPoints;

    public Customer(String name) {
        this.name = Validator.requireText(name, "Customer name");
    }

    public void addLoyaltyPoints(int points) {
        if (points < 0) {
            throw new InvalidInputException("Loyalty points must not be negative");
        }
        loyaltyPoints += points;
    }

    public String getName() {
        return name;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }
}
