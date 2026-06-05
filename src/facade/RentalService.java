package facade;

import factory.*;
import strategy.*;
import decorator.*;
import singleton.*;
import observer.*;

public class RentalService {

    private MobilFactory factory;
    private RentalManager manager;
    private RentalSubject subject;

    public RentalService() {
        factory = new MobilFactory();
        manager = RentalManager.getInstance();
        subject = new RentalSubject();
        subject.addObserver(new CustomerObserver());
        subject.addObserver(new AdminObserver());
    }

    public void prosesRental(
            String namaPenyewa,
            String pilihanMobil,
            String pilihanPaket,
            boolean asuransi,
            boolean driver) {

        Mobil mobil = factory.createMobil(pilihanMobil);

        if (mobil == null) {
            System.out.println("Mobil tidak tersedia!");
            return;
        }

        if (!mobil.isTersedia()) {
            System.out.println("\n[ERROR] Mobil sedang disewa!");
            return;
        }

        RentalStrategy strategy = null;

        switch (pilihanPaket) {
            case "1":
                strategy = new HarianStrategy();
                break;
            case "2":
                strategy = new MingguanStrategy();
                break;
            case "3":
                strategy = new BulananStrategy();
                break;
        }

        if (strategy == null) {
            System.out.println("Paket tidak tersedia!");
            return;
        }

        double total = strategy.hitungBiaya(mobil.getHargaPerHari());

        if (asuransi) {
            AsuransiDecorator decorator = new AsuransiDecorator(total);
            total = decorator.getBiaya();
        }

        if (driver) {
            DriverDecorator decorator = new DriverDecorator(total);
            total = decorator.getBiaya();
        }

        System.out.println("\n=== DETAIL RENTAL ===");
        System.out.println("Mobil : " + mobil.getNama());
        System.out.println("Harga Akhir : Rp" + total);

        manager.simpanTransaksi(
                namaPenyewa,
                mobil.getNama(),
                total);

        // Update status mobil menjadi tidak tersedia dan simpan ke file
        mobil.setTersedia(false);
        factory.saveStatus();

        subject.notifyObservers(
                "Penyewa: "
                + namaPenyewa
                + "\nMobil: "
                + mobil.getNama()
                + "\nStatus: Rental berhasil dibuat.");
    }

    public void tampilkanStatusMobil() {
        System.out.println("\n===== STATUS MOBIL =====");
        Mobil suv = factory.createMobil("1");
        Mobil mpv = factory.createMobil("2");
        Mobil sedan = factory.createMobil("3");

        System.out.println("1. SUV (" + suv.getNama() + ") - " + (suv.isTersedia() ? "Ready" : "Sedang Disewa"));
        System.out.println("2. MPV (" + mpv.getNama() + ") - " + (mpv.isTersedia() ? "Ready" : "Sedang Disewa"));
        System.out.println("3. Sedan (" + sedan.getNama() + ") - " + (sedan.isTersedia() ? "Ready" : "Sedang Disewa"));
    }

    public void kembalikanMobil(String pilihanMobil) {
        Mobil mobil = factory.createMobil(pilihanMobil);
        if (mobil == null) {
            System.out.println("Pilihan mobil tidak valid!");
            return;
        }
        if (mobil.isTersedia()) {
            System.out.println("\nMobil " + mobil.getNama() + " sudah dalam status Ready!");
        } else {
            mobil.setTersedia(true);
            factory.saveStatus();
            System.out.println("\nMobil " + mobil.getNama() + " berhasil dikembalikan. Status diubah menjadi Ready.");
            subject.notifyObservers("Mobil: " + mobil.getNama() + "\nStatus: Telah dikembalikan dan siap disewa kembali.");
        }
    }
}