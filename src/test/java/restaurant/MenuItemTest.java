package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {
    @Test
    void constructorTrimsName() {
        MenuItem item = new MenuItem(" Cake ", new BigDecimal("50"), Category.DESSERT);
        assertEquals("Cake", item.getName());
    }

    @Test
    void constructorStoresPriceWithTwoDecimals() {
        MenuItem item = new MenuItem("Cake", new BigDecimal("50"), Category.DESSERT);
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
