package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LoyaltyProgramTest {
    private final Customer customer = new Customer("Ayse");
    private final Order order = new Order(1, customer, TestData.menu());

    @Test
    void onStatusChangedGivesPointPerFullTenSpent() {
        order.addObserver(new LoyaltyProgram());
        order.addItem("Burger", 1);
        order.pay(new CashPayment(TestData.money("200")), TestData.TODAY);
        assertEquals(12, customer.getLoyaltyPoints());
    }

    @Test
    void onStatusChangedGivesNoPointsForCancelledOrder() {
        order.addObserver(new LoyaltyProgram());
        order.addItem("Burger", 1);
        order.cancel();
        assertEquals(0, customer.getLoyaltyPoints());
    }

    @Test
    void onStatusChangedRejectsNull() {
        assertThrows(InvalidInputException.class, () -> new LoyaltyProgram().onStatusChanged(null));
    }
}
