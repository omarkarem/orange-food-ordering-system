import java.util.ArrayList;
import java.util.List;

public class Menu {
    // Attributes
    private List<MenuItem> items;

    // constructor
    public Menu() {
        items = new ArrayList<>();
    }

    // methods

    public void addMenuItem(MenuItem item) {
        items.add(item);
    }

    public void displayMenu() {
        for (int i = 0; i < items.size(); i++) {
            MenuItem currMenuItem = items.get(i);
            System.out.println(i + 1 + ":" + currMenuItem.toString());
        }
    }

}
