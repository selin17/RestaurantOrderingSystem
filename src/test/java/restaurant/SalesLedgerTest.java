package restaurant;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SalesLedgerTest {
    private final SalesLedger ledger = new SalesLedger();
    private final Order order = new Order(1, new Customer("Ayse"), TestData.menu());

    @Test
    void onStatusChangedRecordsPaidOrderOnce() {
        order.addItem("Cola", 2);
        order.pay(new CashPayment(TestData.money("100")), TestData.TODAY);
        ledger.onStatusChanged(order);
        ledger.onStatusChanged(order);
        assertEquals(List.of(order), ledger.getPaidOrders());
    }

    @Test
    void getTotalRevenueSumsPaidOrders() {
        order.addItem("Cola", 2);
        order.pay(new CashPayment(TestData.money("100")), TestData.TODAY);
        ledger.onStatusChanged(order);
        assertEquals(TestData.money("60.00"), ledger.getTotalRevenue());
    }

    @Test
    void onStatusChangedIgnoresCancelledOrder() {
        order.cancel();
        ledger.onStatusChanged(order);
        assertEquals(TestData.money("0.00"), ledger.getTotalRevenue());
    }

    @Test
    void onStatusChangedRejectsNull() {
        assertThrows(InvalidInputException.class, () -> ledger.onStatusChanged(null));
    }

    @Test
    void getTotalRevenueIsZeroWithoutSales() {
        assertEquals(TestData.money("0.00"), ledger.getTotalRevenue());
    }
}
