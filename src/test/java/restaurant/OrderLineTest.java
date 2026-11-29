package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderLineTest {
    private final MenuItem cola = TestData.menu().findItem("Cola");

    @Test
    void constructorRejectsMissingItem() {
        assertThrows(InvalidInputException.class, () -> new OrderLine(null, 1));
    }

    @Test
    void constructorRejectsZeroQuantity() {
        assertThrows(InvalidInputException.class, () -> new OrderLine(cola, 0));
    }

    @Test
    void getSubtotalMultipliesPriceByQuantity() {
        assertEquals(TestData.money("90.00"), new OrderLine(cola, 3).getSubtotal());
    }
}
