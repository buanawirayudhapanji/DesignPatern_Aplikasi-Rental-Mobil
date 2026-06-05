package factory;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class MobilFactory {
    private final Map<String, Mobil> cache = new HashMap<>();
    private final String FILE_PATH = "data/mobil_status.txt";

    public MobilFactory() {
        cache.put("1", new SUV());
        cache.put("2", new MPV());
        cache.put("3", new Sedan());

        // Ensure data directory exists
        File folder = new File("data");
        if (!folder.exists()) {
            folder.mkdir();
        }

        loadStatus();
    }

    public Mobil createMobil(String tipe) {
        return cache.get(tipe);
    }

    public Map<String, Mobil> getAllMobil() {
        return cache;
    }

    public void loadStatus() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            saveStatus();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    String nama = parts[0].trim();
                    boolean tersedia = Boolean.parseBoolean(parts[1].trim());
                    for (Mobil mobil : cache.values()) {
                        if (mobil.getNama().equalsIgnoreCase(nama)) {
                            mobil.setTersedia(tersedia);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file status mobil!");
        }
    }

    public void saveStatus() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Mobil mobil : cache.values()) {
                writer.write(mobil.getNama() + " | " + mobil.isTersedia());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file status mobil!");
        }
    }
}