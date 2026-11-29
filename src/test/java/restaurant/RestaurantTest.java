package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {
    private final SalesLedger ledger = new SalesLedger();
    private final Restaurant restaurant = new Restaurant(TestData.menu(), List.of(ledger));

    @Test
    void constructorRejectsMissingMenu() {
        assertThrows(InvalidInputException.class, () -> new Restaurant(null, List.of()));
    }

    @Test
    void constructorRejectsNullObserver() {
        List<OrderObserver> observers = Arrays.asList((OrderObserver) null);
        assertThrows(InvalidInputException.class, () -> new Restaurant(TestData.menu(), observers));
    }

    @Test
    void getMenuReturnsAllItems() {
        assertEquals(2, restaurant.getMenu().size());
    }

    @Test
    void getMenuDoesNotAllowOutsideChanges() {
        List<MenuItem> items = restaurant.getMenu();
        assertThrows(UnsupportedOperationException.class, items::clear);
    }

    @Test
    void createOrderGivesIncreasingIds() {
        Customer customer = new Customer("Ayse");
        assertEquals(1, restaurant.createOrder(customer).getId());
        assertEquals(2, restaurant.createOrder(customer).getId());
    }

    @Test
    void createOrderAttachesObservers() {
        Order order = restaurant.createOrder(new Customer("Ayse"));
        order.addItem("Cola", 1);
        order.pay(new CashPayment(TestData.money("30")), TestData.TODAY);
        assertEquals(List.of(order), ledger.getPaidOrders());
    }

    @Test
    void createOrderRejectsMissingCustomer() {
        assertThrows(InvalidInputException.class, () -> restaurant.createOrder(null));
    }
}
