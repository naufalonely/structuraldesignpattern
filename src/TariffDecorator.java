public abstract class TariffDecorator implements TariffCalculator {
    protected TariffCalculator calculator;

    public TariffDecorator(TariffCalculator calculator) {
        this.calculator = calculator;
    }
}