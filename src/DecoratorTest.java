public class DecoratorTest {

    public static void main(String[] args) {

        System.out.println("=== Testing Decorator Pattern ===");

        TariffCalculator basicTariff = new BasicTariff();

        TariffCalculator tariffWithPenalty =
                new PenaltyDecorator(basicTariff);

        TariffCalculator tariffWithDiscount =
                new DiscountDecorator(basicTariff);

        TariffCalculator tariffWithPenaltyAndDiscount =
                new PenaltyDecorator(
                        new DiscountDecorator(basicTariff)
                );

        System.out.println("Tarif normal: Rp " + basicTariff.calculate());
        System.out.println("Tarif + denda: Rp " + tariffWithPenalty.calculate());
        System.out.println("Tarif + diskon: Rp " + tariffWithDiscount.calculate());
        System.out.println("Tarif + denda & diskon: Rp " + tariffWithPenaltyAndDiscount.calculate());
    }
}