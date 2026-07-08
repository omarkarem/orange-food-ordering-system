public class Main {
    public static void main(String[] args) {
        Menu myMenu = new Menu();
        MenuItem item1 = new MenuItem("burger", 10, "yummy");
        MenuItem item2 = new MenuItem("Pizza", 20, "cheesy");

        myMenu.addMenuItem(item1);
        myMenu.addMenuItem(item2);

        myMenu.displayMenu();

        Order myOrder = new Order();
        myOrder.addItem(item1);
        myOrder.addItem(item2);

        myOrder.printSummary();

        CashPayment cash = new CashPayment();
        CreditPayment cred = new CreditPayment();

        myOrder.setPaymentMethod(cash);
        myOrder.processPayment();

        myOrder.setPaymentMethod(cred);
        myOrder.processPayment();

        Customer c = new Customer("ali", "ali@example.com");
        NotificationService n = new NotificationService();

        n.sendNotification(c, "welcome to our restaurant");

    }
}
