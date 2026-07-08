public class MenuItem {
    // Attributes
    private String name;
    private double price;
    private String description;

    // Constructor
    public MenuItem(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    // helper method to print the item
    @Override
    public String toString() {
        return name + " - $" + price + " (" + description + ")";
    }
}
