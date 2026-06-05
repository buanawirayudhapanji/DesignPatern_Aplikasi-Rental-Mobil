package strategy;

public class HarianStrategy implements RentalStrategy {

    @Override
    public double hitungBiaya(double hargaPerHari) {
        return hargaPerHari;
    }
}