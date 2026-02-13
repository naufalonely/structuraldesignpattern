public class QRISPaymentAdapter implements PaymentAdapter {
    public void pay(int amount) {
        System.out.println("Paid via QRIS: " + amount);
    }
}