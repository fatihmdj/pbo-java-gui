package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class KontakStorage {
    public static ArrayList<Kontak> muatDariCsv(String filePath) throws IOException {
        ArrayList<Kontak> daftarKontak = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return daftarKontak;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] data = line.split(",");
                if (data.length == 4) {
                    daftarKontak.add(new Kontak(
                            data[0].trim(),
                            data[1].trim(),
                            data[2].trim(),
                            data[3].trim()
                    ));
                }
            }
        }
        return daftarKontak;
    }

    public static void simpanKeCsv(String filePath, ArrayList<Kontak> daftarKontak) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("Nama,NomorHP,Email,Kategori");
            writer.newLine();
            for (Kontak k : daftarKontak) {
                writer.write(k.toCsvRow());
                writer.newLine();
            }
        }
    }
}
