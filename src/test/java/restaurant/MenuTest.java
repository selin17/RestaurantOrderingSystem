package restaurant;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {
    @Test
    void addItemPutsItemOnMenu() {
        Menu menu = new Menu();
        MenuItem tea = new MenuItem("Tea", BigDecimal.TEN, Category.DRINK);
        menu.addItem(tea);
        assertEquals(List.of(tea), menu.getItems());
    }

    @Test
    void addItemRejectsDuplicateName() {
        Menu menu = TestData.menu();
        MenuItem copy = new MenuItem("Cola", BigDecimal.TEN, Category.DRINK);
        assertThrows(DuplicateItemException.class, () -> menu.addItem(copy));
    }

    @Test
    void addItemRejectsNull() {
        assertThrows(InvalidInputException.class, () -> new Menu().addItem(null));
    }

    @Test
    void findItemReturnsMatchingItem() {
        assertEquals("Cola", TestData.menu().findItem("Cola").getName());
    }

    @Test
    void findItemRejectsUnknownName() {
        assertThrows(ItemNotFoundException.class, () -> TestData.menu().findItem("Pizza"));
    }

    @Test
    void findItemRejectsBlankName() {
        assertThrows(InvalidInputException.class, () -> TestData.menu().findItem(" "));
    }

    @Test
    void getItemsReturnsUnmodifiableList() {
        List<MenuItem> items = TestData.menu().getItems();
        assertThrows(UnsupportedOperationException.class, items::clear);
    }
}
