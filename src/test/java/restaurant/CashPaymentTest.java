package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CashPaymentTest {
    @Test
    void constructorRejectsNegativeCash() {
        assertThrows(InvalidInputException.class, () -> new CashPayment(TestData.money("-1")));
    }

    @Test
    void payReturnsCorrectChange() {
        Payment payment = new CashPayment(TestData.money("100")).pay(TestData.money("75.50"), TestData.TODAY);
        assertEquals(TestData.money("24.50"), payment.change());
    }

    @Test
    void payAcceptsExactCash() {
        Payment payment = new CashPayment(TestData.money("100")).pay(TestData.money("100"), TestData.TODAY);
        assertEquals(TestData.money("0.00"), payment.change());
    }

    @Test
    void payRejectsInsufficientCash() {
        CashPayment cash = new CashPayment(TestData.money("10"));
        assertThrows(PaymentFailedException.class, () -> cash.pay(TestData.money("10.01"), TestData.TODAY));
    }

    @Test
    void payRejectsMissingDate() {
        CashPayment cash = new CashPayment(TestData.money("10"));
        assertThrows(InvalidInputException.class, () -> cash.pay(TestData.money("5"), null));
    }
}
