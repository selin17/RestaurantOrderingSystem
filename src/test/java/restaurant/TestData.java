package restaurant;

import java.math.BigDecimal;
import java.time.LocalDate;

final class TestData {
    static final LocalDate TODAY = LocalDate.of(2026, 12, 1);

    private TestData() {
    }

    static BigDecimal money(String value) {
        return new BigDecimal(value);
    }

    static Menu menu() {
        Menu menu = new Menu();
        menu.addItem(new MenuItem("Burger", money("120.50"), Category.FOOD));
        menu.addItem(new MenuItem("Cola", money("30.00"), Category.DRINK));
        return menu;
    }
}
