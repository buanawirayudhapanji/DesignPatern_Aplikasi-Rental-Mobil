import facade.RentalService;
import singleton.RentalManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        RentalService service = new RentalService();
        RentalManager manager = RentalManager.getInstance();

        boolean running = true;

        while (running) {
            System.out.println("\n===== MENU ADMIN RENTAL MOBIL =====");
            System.out.println("1. Proses Sewa Mobil");
            System.out.println("2. Lihat Status Mobil");
            System.out.println("3. Kembalikan Mobil");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            String menu = input.nextLine();

            switch (menu) {
                case "1":
                    System.out.print("\nNama Penyewa: ");
                    String namaPenyewa = input.nextLine();

                    System.out.println("\n===== PILIH MOBIL =====");
                    System.out.println("1. SUV");
                    System.out.println("2. MPV");
                    System.out.println("3. Sedan");
                    System.out.print("Pilih mobil: ");
                    String pilihanMobil = input.nextLine();

                    System.out.println("\n===== PAKET RENTAL =====");
                    System.out.println("1. Harian");
                    System.out.println("2. Mingguan");
                    System.out.println("3. Bulanan");
                    System.out.print("Pilih paket: ");
                    String pilihanPaket = input.nextLine();

                    System.out.print("\nTambah asuransi? (y/n): ");
                    String asuransi = input.nextLine();

                    System.out.print("Tambah driver? (y/n): ");
                    String driver = input.nextLine();

                    service.prosesRental(
                            namaPenyewa,
                            pilihanMobil,
                            pilihanPaket,
                            asuransi.equalsIgnoreCase("y"),
                            driver.equalsIgnoreCase("y"));
                    break;

                case "2":
                    service.tampilkanStatusMobil();
                    break;

                case "3":
                    System.out.println("\n===== KEMBALIKAN MOBIL =====");
                    System.out.println("1. SUV");
                    System.out.println("2. MPV");
                    System.out.println("3. Sedan");
                    System.out.print("Pilih mobil yang dikembalikan: ");
                    String dikembalikan = input.nextLine();

                    service.kembalikanMobil(dikembalikan);
                    break;

                case "4":
                    manager.tampilkanTransaksi();
                    break;

                case "5":
                    running = false;
                    System.out.println("Terima kasih telah menggunakan sistem rental mobil.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }
        }

        input.close();
    }
}