public class DiscountDecorator extends TariffDecorator {

    public DiscountDecorator(TariffCalculator calculator) {
        super(calculator);
    }

    @Override
    public int calculate() {
        return calculator.calculate() - 2000;
    }
}