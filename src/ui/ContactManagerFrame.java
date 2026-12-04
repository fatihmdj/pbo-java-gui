package ui;

import model.Kontak;
import model.KontakStorage;
import model.KontakValidator;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;

public class ContactManagerFrame extends JFrame {
    private static final String CSV_FILE = "kontak.csv";

    private final ArrayList<Kontak> daftarKontak = new ArrayList<>();
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField txtNama = new JTextField(15);
    private final JTextField txtNomorHp = new JTextField(15);
    private final JTextField txtEmail = new JTextField(15);
    private final JComboBox<String> cmbKategori = new JComboBox<>(new String[]{"Keluarga", "Teman", "Kerja", "Lainnya"});
    private final JTextField txtCari = new JTextField(15);

    public ContactManagerFrame() {
        setTitle("Aplikasi Daftar Kontak");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Data Kontak"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nama:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Nomor HP:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtNomorHp, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtEmail, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Kategori:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbKategori, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUpdate = new JButton("Update");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        JButton btnSimpanCsv = new JButton("Simpan CSV");

        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnReset);
        buttonPanel.add(btnSimpanCsv);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Cari Nama:"));
        searchPanel.add(txtCari);
        JButton btnCari = new JButton("Cari");
        JButton btnTampilkanSemua = new JButton("Semua");
        searchPanel.add(btnCari);
        searchPanel.add(btnTampilkanSemua);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        String[] kolom = {"Nama", "Nomor HP", "Email", "Kategori"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtNama.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtNomorHp.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtEmail.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    cmbKategori.setSelectedItem(tableModel.getValueAt(selectedRow, 3).toString());
                }
            }
        });

        btnTambah.addActionListener(e -> tambahKontak());
        btnUpdate.addActionListener(e -> updateKontak());
        btnHapus.addActionListener(e -> hapusKontak());
        btnReset.addActionListener(e -> resetForm());
        btnSimpanCsv.addActionListener(e -> simpanKeCsv());
        btnCari.addActionListener(e -> cariKontak());
        btnTampilkanSemua.addActionListener(e -> refreshTabel(daftarKontak));

        muatDariCsv();
    }

    private void tambahKontak() {
        try {
            Kontak kontak = KontakValidator.validasi(
                    txtNama.getText(),
                    txtNomorHp.getText(),
                    txtEmail.getText(),
                    (String) cmbKategori.getSelectedItem()
            );
            daftarKontak.add(kontak);
            refreshTabel(daftarKontak);
            resetForm();
            JOptionPane.showMessageDialog(this, "Kontak berhasil ditambahkan.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateKontak() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Pilih kontak di tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Kontak kontakBaru = KontakValidator.validasi(
                    txtNama.getText(),
                    txtNomorHp.getText(),
                    txtEmail.getText(),
                    (String) cmbKategori.getSelectedItem()
            );
            String namaLama = tableModel.getValueAt(selectedRow, 0).toString();
            String hpLama = tableModel.getValueAt(selectedRow, 1).toString();

            for (int i = 0; i < daftarKontak.size(); i++) {
                Kontak k = daftarKontak.get(i);
                if (k.getNama().equals(namaLama) && k.getNomorHp().equals(hpLama)) {
                    daftarKontak.set(i, kontakBaru);
                    break;
                }
            }
            refreshTabel(daftarKontak);
            resetForm();
            JOptionPane.showMessageDialog(this, "Kontak berhasil diperbarui.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void hapusKontak() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Pilih kontak yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nama = tableModel.getValueAt(selectedRow, 0).toString();
        String hp = tableModel.getValueAt(selectedRow, 1).toString();

        daftarKontak.removeIf(k -> k.getNama().equals(nama) && k.getNomorHp().equals(hp));
        refreshTabel(daftarKontak);
        resetForm();
        JOptionPane.showMessageDialog(this, "Kontak berhasil dihapus.");
    }

    private void cariKontak() {
        String keyword = txtCari.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            refreshTabel(daftarKontak);
            return;
        }

        ArrayList<Kontak> hasil = new ArrayList<>();
        for (Kontak k : daftarKontak) {
            if (k.getNama().toLowerCase().contains(keyword)) {
                hasil.add(k);
            }
        }
        refreshTabel(hasil);
    }

    private void refreshTabel(ArrayList<Kontak> list) {
        tableModel.setRowCount(0);
        for (Kontak k : list) {
            tableModel.addRow(new Object[]{k.getNama(), k.getNomorHp(), k.getEmail(), k.getKategori()});
        }
    }

    private void resetForm() {
        txtNama.setText("");
        txtNomorHp.setText("");
        txtEmail.setText("");
        cmbKategori.setSelectedIndex(0);
        table.clearSelection();
    }

    private void simpanKeCsv() {
        try {
            KontakStorage.simpanKeCsv(CSV_FILE, daftarKontak);
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke " + CSV_FILE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan file: " + ex.getMessage(), "Error I/O", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void muatDariCsv() {
        try {
            daftarKontak.clear();
            daftarKontak.addAll(KontakStorage.muatDariCsv(CSV_FILE));
            refreshTabel(daftarKontak);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal membaca file CSV: " + ex.getMessage(), "Error I/O", JOptionPane.ERROR_MESSAGE);
        }
    }
}
