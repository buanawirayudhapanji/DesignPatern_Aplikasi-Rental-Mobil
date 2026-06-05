package factory;

public class Sedan implements Mobil {

    private boolean tersedia = true;

    @Override
    public String getNama() {
        return "Honda Civic";
    }

    @Override
    public double getHargaPerHari() {
        return 400000;
    }

    @Override
    public boolean isTersedia() {
        return tersedia;
    }

    @Override
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}