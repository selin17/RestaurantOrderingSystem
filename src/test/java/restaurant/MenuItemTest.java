package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {
    @Test
    void constructorCreatesItemWithTrimmedNameAndTwoDecimalPrice() {
        MenuItem item = new MenuItem(" Cake ", new BigDecimal("50"), Category.DESSERT);
        assertEquals("Cake", item.getName());
        assertEquals(new BigDecimal("50.00"), item.getPrice());
    }

    @Test
    void constructorRejectsBlankName() {
        assertThrows(InvalidInputException.class,
                () -> new MenuItem("  ", BigDecimal.ONE, Category.FOOD));
    }

    @Test
    void constructorRejectsZeroPrice() {
        assertThrows(InvalidInputException.class,
                () -> new MenuItem("Cake", BigDecimal.ZERO, Category.DESSERT));
    }

    @Test
    void constructorRejectsPriceWithThreeDecimals() {
        assertThrows(InvalidInputException.class,
                () -> new MenuItem("Cake", new BigDecimal("1.005"), Category.DESSERT));
    }

    @Test
    void constructorRejectsMissingCategory() {
        assertThrows(InvalidInputException.class,
                () -> new MenuItem("Cake", BigDecimal.ONE, null));
    }
}
