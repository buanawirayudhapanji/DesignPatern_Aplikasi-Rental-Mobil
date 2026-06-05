package decorator;

public class DriverDecorator extends MobilDecorator {
    private static final double DRIVER_COST = 200000;

    public DriverDecorator(double biaya) {
        super(biaya);
    }

    @Override
    public double getBiaya() {
        return biaya + DRIVER_COST;
    }
}
