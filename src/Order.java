import java.util.ArrayList;

public class Order {
    // attributes
    private ArrayList<MenuItem> items;
    private PaymentMethod paymentMethod;

    // constructor
    public Order() {
        items = new ArrayList<>();
    }

    // methods

    // adds an item to the order
    public void addItem(MenuItem item) {
        items.add(item);
    }

    // calculates the total of the order
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            total = total + items.get(i).getPrice();
        }
        return total;
    }

    // receipt
    public void printSummary() {
        System.out.println("==== Reciept  =====");

        // loop to print all items in the order
        for (int i = 0; i < items.size(); i++) {
            MenuItem current = items.get(i);
            System.out.println(i + 1 + ":" + current.getName() + " - " + current.getPrice());

        }
        System.out.println("Total:" + calculateTotal());
    }

    public void setPaymentMethod(PaymentMethod method) {
        this.paymentMethod = method;
    }

    public void processPayment() {
        double finalAmount = calculateTotal();
        paymentMethod.pay(finalAmount);
    }
}
