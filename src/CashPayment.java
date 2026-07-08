public class CashPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Successfully paid $" + amount + " using Cash.");

    }

}
