public class PenaltyDecorator extends TariffDecorator {

    public PenaltyDecorator(TariffCalculator calculator) {
        super(calculator);
    }

    @Override
    public int calculate() {
        return calculator.calculate() + 5000;
    }
}