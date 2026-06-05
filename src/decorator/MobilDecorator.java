package decorator;

public abstract class MobilDecorator {

    protected double biaya;

    public MobilDecorator(double biaya) {
        this.biaya = biaya;
    }

    public abstract double getBiaya();
}