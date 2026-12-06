package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private final Order order = new Order(1, new Customer("Ayse"), TestData.menu());

    private Payment payWithCash() {
        return order.pay(new CashPayment(TestData.money("1000")), TestData.TODAY);
    }

    @Test
    void constructorRejectsNonPositiveId() {
        assertThrows(InvalidInputException.class,
                () -> new Order(0, new Customer("Ayse"), TestData.menu()));
    }

    @Test
    void constructorRejectsMissingCustomer() {
        assertThrows(InvalidInputException.class, () -> new Order(1, null, TestData.menu()));
    }

    @Test
    void addItemMergesSameItemIntoOneLine() {
        order.addItem("Cola", 1);
        order.addItem("Cola", 2);
        assertEquals(1, order.getLines().size());
    }

    @Test
    void addItemAddsUpQuantitiesOfSameItem() {
        order.addItem("Cola", 1);
        order.addItem("Cola", 2);
        assertEquals(3, order.getLines().get(0).quantity());
    }

    @Test
    void addItemRejectsItemNotOnMenu() {
        assertThrows(ItemNotFoundException.class, () -> order.addItem("Pizza", 1));
    }

    @Test
    void addItemRejectsNegativeQuantity() {
        assertThrows(InvalidInputException.class, () -> order.addItem("Cola", -1));
    }

    @Test
    void rejectedAddItemKeepsExistingQuantity() {
        order.addItem("Cola", 2);
        assertThrows(InvalidInputException.class, () -> order.addItem("Cola", -1));
        assertEquals(2, order.getLines().get(0).quantity());
    }

    @Test
    void addItemRejectsPaidOrder() {
        order.addItem("Cola", 1);
        payWithCash();
        assertThrows(InvalidOrderStateException.class, () -> order.addItem("Cola", 1));
    }

    @Test
    void removeItemRemovesWholeLine() {
        order.addItem("Cola", 3);
        order.removeItem("Cola");
        assertTrue(order.getLines().isEmpty());
    }

    @Test
    void removeItemRejectsItemNotInOrder() {
        assertThrows(ItemNotFoundException.class, () -> order.removeItem("Cola"));
    }

    @Test
    void removeItemRejectsCancelledOrder() {
        order.addItem("Cola", 1);
        order.cancel();
        assertThrows(InvalidOrderStateException.class, () -> order.removeItem("Cola"));
    }

    @Test
    void getTotalSumsAllLines() {
        order.addItem("Burger", 2);
        order.addItem("Cola", 1);
        assertEquals(TestData.money("271.00"), order.getTotal());
    }

    @Test
    void getTotalIsZeroForEmptyOrder() {
        assertEquals(TestData.money("0.00"), order.getTotal());
    }

    @Test
    void payMarksOrderPaid() {
        order.addItem("Cola", 1);
        payWithCash();
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void payChargesOrderTotal() {
        order.addItem("Cola", 1);
        Payment payment = payWithCash();
        assertEquals(TestData.money("30.00"), payment.amount());
    }

    @Test
    void payRejectsEmptyOrder() {
        assertThrows(EmptyOrderException.class, this::payWithCash);
    }

    @Test
    void payRejectsSecondPayment() {
        order.addItem("Cola", 1);
        payWithCash();
        assertThrows(InvalidOrderStateException.class, this::payWithCash);
    }

    @Test
    void payRejectsMissingPaymentMethod() {
        order.addItem("Cola", 1);
        assertThrows(InvalidInputException.class, () -> order.pay(null, TestData.TODAY));
    }

    @Test
    void payRejectsFailedPayment() {
        order.addItem("Cola", 1);
        assertThrows(PaymentFailedException.class,
                () -> order.pay(new CashPayment(BigDecimal.ONE), TestData.TODAY));
    }

    @Test
    void failedPaymentKeepsOrderOpen() {
        order.addItem("Cola", 1);
        assertThrows(PaymentFailedException.class,
                () -> order.pay(new CashPayment(BigDecimal.ONE), TestData.TODAY));
        assertEquals(OrderStatus.OPEN, order.getStatus());
    }

    @Test
    void failedPaymentDoesNotNotifyObservers() {
        List<OrderStatus> seen = new ArrayList<>();
        order.addObserver(o -> seen.add(o.getStatus()));
        order.addItem("Cola", 1);
        assertThrows(PaymentFailedException.class,
                () -> order.pay(new CashPayment(BigDecimal.ONE), TestData.TODAY));
        assertTrue(seen.isEmpty());
    }

    @Test
    void cancelMarksOrderCancelledAndNotifiesObserver() {
        List<OrderStatus> seen = new ArrayList<>();
        order.addObserver(o -> seen.add(o.getStatus()));
        order.cancel();
        assertEquals(List.of(OrderStatus.CANCELLED), seen);
    }

    @Test
    void cancelRejectsPaidOrder() {
        order.addItem("Cola", 1);
        payWithCash();
        assertThrows(InvalidOrderStateException.class, order::cancel);
    }

    @Test
    void addObserverNotifiesSameObserverOnlyOnce() {
        List<OrderStatus> seen = new ArrayList<>();
        OrderObserver observer = o -> seen.add(o.getStatus());
        order.addObserver(observer);
        order.addObserver(observer);
        order.cancel();
        assertEquals(1, seen.size());
    }

    @Test
    void addObserverRejectsNull() {
        assertThrows(InvalidInputException.class, () -> order.addObserver(null));
    }
}
