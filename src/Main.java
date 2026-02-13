//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Adapter test
        PaymentAdapter qris = new QRISPaymentAdapter();
        qris.pay(12000);

        // Facade test
        ExitGateFacade gate = new ExitGateFacade();
        gate.processExit("B1234XYZ");

        // Decorator test
        TariffCalculator tariff =
                new PenaltyDecorator(
                        new DiscountDecorator(
                                new BasicTariff()
                        )
                );

        System.out.println("Total bayar: Rp " + tariff.calculate());
    }
}