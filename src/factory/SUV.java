package factory;

public class SUV implements Mobil {

    private boolean tersedia = true;

    @Override
    public String getNama() {
        return "Toyota Fortuner";
    }

    @Override
    public double getHargaPerHari() {
        return 500000;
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