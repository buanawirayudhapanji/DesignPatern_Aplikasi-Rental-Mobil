package singleton;

import java.io.*;
import java.util.ArrayList;

public class RentalManager {


    private static RentalManager instance;

    private ArrayList<String> daftarTransaksi;

    private final String FILE_PATH = "data/transaksi.txt";

    private RentalManager() {

        daftarTransaksi = new ArrayList<>();

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdir();
        }

        loadTransaksi();
    }

    public static RentalManager getInstance() {

        if (instance == null) {
            instance = new RentalManager();
        }

        return instance;
    }

    private void loadTransaksi() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    daftarTransaksi.add(line);
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println(
                    "Gagal membaca file transaksi!");
        }
    }

    public void simpanTransaksi(
            String namaPenyewa,
            String namaMobil,
            double totalHarga) {

        String transaksi =
                namaPenyewa +
                " | " +
                namaMobil +
                " | Rp" +
                totalHarga;


        daftarTransaksi.add(transaksi);

        try {

            FileWriter writer =
                    new FileWriter(FILE_PATH, true);

            writer.write(transaksi + "\n");

            writer.close();

            System.out.println(
                    "\nTransaksi berhasil disimpan!");

        } catch (IOException e) {

            System.out.println(
                    "Gagal menyimpan transaksi!");
        }
    }

    public void tampilkanTransaksi() {

        System.out.println(
                "\n===== DAFTAR TRANSAKSI =====");

        if (daftarTransaksi.isEmpty()) {

            System.out.println(
                    "Belum ada transaksi.");

            return;
        }

        System.out.println(
                "Jumlah Transaksi: "
                        + daftarTransaksi.size());

        for (int i = 0;
            i < daftarTransaksi.size();
            i++) {

            System.out.println(
                    (i + 1)
                            + ". "
                            + daftarTransaksi.get(i));
        }
    }


}
