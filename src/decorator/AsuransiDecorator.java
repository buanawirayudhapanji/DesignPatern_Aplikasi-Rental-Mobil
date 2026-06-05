package decorator;

public class AsuransiDecorator extends MobilDecorator {

    public AsuransiDecorator(double biaya) {
        super(biaya);
    }

    @Override
    public double getBiaya() {
        return biaya + 100000;
    }
}