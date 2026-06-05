package strategy;

public class BulananStrategy implements RentalStrategy {

    @Override
    public double hitungBiaya(double hargaPerHari) {
        return hargaPerHari * 30 * 0.8;
    }
}