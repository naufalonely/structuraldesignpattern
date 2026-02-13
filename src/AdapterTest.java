public class AdapterTest {

    public static void main(String[] args) {

        System.out.println("=== Testing Adapter Pattern ===");

        PaymentAdapter qrisPayment = new QRISPaymentAdapter();
        PaymentAdapter cashPayment = new CashPaymentAdapter();

        qrisPayment.pay(12000);
        cashPayment.pay(8000);
    }
}