package restaurant;

import java.math.BigDecimal;

public class MenuItem {
    private final String name;
    private final BigDecimal price;
    private final Category category;

    public MenuItem(String name, BigDecimal price, Category category) {
        this.name = Validator.requireText(name, "Item name");
        this.price = Validator.requirePositiveMoney(price, "Price");
        this.category = Validator.requireNonNull(category, "Category");
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }
}
