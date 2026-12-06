package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CardPaymentTest {
    private final CardPayment card = new CardPayment(TestData.money("200"), TestData.TODAY);

    @Test
    void constructorRejectsMissingExpiryDate() {
        assertThrows(InvalidInputException.class, () -> new CardPayment(BigDecimal.TEN, null));
    }

    @Test
    void payReducesAvailableLimit() {
        card.pay(TestData.money("50"), TestData.TODAY);
        assertEquals(TestData.money("150.00"), card.getAvailableLimit());
    }

    @Test
    void payAcceptsAmountEqualToLimitOnExpiryDate() {
        Payment payment = card.pay(TestData.money("200"), TestData.TODAY);
        assertEquals(TestData.money("200.00"), payment.amount());
    }

    @Test
    void payRejectsExpiredCard() {
        assertThrows(PaymentFailedException.class,
                () -> card.pay(BigDecimal.TEN, TestData.TODAY.plusDays(1)));
    }

    @Test
    void payRejectsAmountOverLimit() {
        assertThrows(PaymentFailedException.class,
                () -> card.pay(TestData.money("200.01"), TestData.TODAY));
    }

    @Test
    void rejectedPaymentKeepsAvailableLimit() {
        assertThrows(PaymentFailedException.class,
                () -> card.pay(TestData.money("200.01"), TestData.TODAY));
        assertEquals(TestData.money("200.00"), card.getAvailableLimit());
    }

    @Test
    void payRejectsZeroAmount() {
        assertThrows(InvalidInputException.class, () -> card.pay(BigDecimal.ZERO, TestData.TODAY));
    }
}
