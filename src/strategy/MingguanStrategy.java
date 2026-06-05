package strategy;

public class MingguanStrategy implements RentalStrategy {

    @Override
    public double hitungBiaya(double hargaPerHari) {
        return hargaPerHari * 7 * 0.9;
    }
}