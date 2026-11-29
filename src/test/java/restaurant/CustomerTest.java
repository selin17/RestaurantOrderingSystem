package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {
    @Test
    void constructorRejectsBlankName() {
        assertThrows(InvalidInputException.class, () -> new Customer(""));
    }

    @Test
    void addLoyaltyPointsIncreasesBalance() {
        Customer customer = new Customer("Ayse");
        customer.addLoyaltyPoints(5);
        customer.addLoyaltyPoints(3);
        assertEquals(8, customer.getLoyaltyPoints());
    }

    @Test
    void addLoyaltyPointsRejectsNegativeValue() {
        Customer customer = new Customer("Ayse");
        assertThrows(InvalidInputException.class, () -> customer.addLoyaltyPoints(-1));
    }
}
