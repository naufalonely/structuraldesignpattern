public class CashPaymentAdapter implements PaymentAdapter {
    public void pay(int amount) {
        System.out.println("Paid by cash: " + amount);
    }
}