package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
