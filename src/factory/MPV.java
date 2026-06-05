package factory;

public class MPV implements Mobil {

    private boolean tersedia = true;

    @Override
    public String getNama() {
        return "Toyota Avanza";
    }

    @Override
    public double getHargaPerHari() {
        return 300000;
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