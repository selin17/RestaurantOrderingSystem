package restaurant;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Menu {
    private final Map<String, MenuItem> items = new LinkedHashMap<>();

    public void addItem(MenuItem item) {
        Validator.requireNonNull(item, "Menu item");
        if (items.containsKey(item.getName())) {
            throw new DuplicateItemException("Item is already on the menu: " + item.getName());
        }
        items.put(item.getName(), item);
    }

    public MenuItem findItem(String name) {
        String key = Validator.requireText(name, "Item name");
        MenuItem item = items.get(key);
        if (item == null) {
            throw new ItemNotFoundException("Item is not on the menu: " + key);
        }
        return item;
    }

    public List<MenuItem> getItems() {
        return List.copyOf(items.values());
    }
}
