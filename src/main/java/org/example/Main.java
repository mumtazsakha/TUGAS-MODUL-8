package org.example;
import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class Main extends JFrame {


    JTextField namaProduk = new JTextField();
    JTextField jumlahProduksi = new JTextField();

    JTextField[] namaBahan = new JTextField[3];
    JTextField[] jumlahBahan = new JTextField[3];
    JTextField[] hargaBahan = new JTextField[3];

    JTextField biayaTambahan = new JTextField();

    JLabel hasilHPP = new JLabel("Total HPP: Rp 0");
    JLabel hasilSatuan = new JLabel("HPP per Produk: Rp 0");

    NumberFormat rupiah =
            NumberFormat.getCurrencyInstance(new Locale("id", "ID"));


    public Main() {

        setTitle("Kalkulator Harga Pokok Produksi");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel judul = new JLabel(
                "KALKULATOR HARGA POKOK PRODUKSI",
                SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 20));


        panel.add(new JLabel("Nama Produk"));
        panel.add(namaProduk);

        panel.add(new JLabel("Jumlah Produksi"));
        panel.add(jumlahProduksi);


        panel.add(new JLabel("Nama Bahan"));
        panel.add(new JLabel("Jumlah dan Harga"));

        for (int i = 0; i < 3; i++) {

            namaBahan[i] = new JTextField();
            jumlahBahan[i] = new JTextField();
            hargaBahan[i] = new JTextField();

            JPanel bahan = new JPanel(new GridLayout(1, 2, 5, 5));

            bahan.add(jumlahBahan[i]);
            bahan.add(hargaBahan[i]);

            panel.add(namaBahan[i]);
            panel.add(bahan);
        }


        panel.add(new JLabel("Biaya Tambahan"));
        panel.add(biayaTambahan);


        JButton hitung = new JButton("Hitung HPP");
        JButton reset = new JButton("Reset");

        panel.add(hitung);
        panel.add(reset);

        panel.add(hasilHPP);
        panel.add(hasilSatuan);

        JLabel watermark = new JLabel(
                "Kelompok17 Shift03",
                SwingConstants.CENTER
        );

        JPanel utama = new JPanel(new BorderLayout(10, 10));

        utama.add(judul, BorderLayout.NORTH);
        utama.add(panel, BorderLayout.CENTER);
        utama.add(watermark, BorderLayout.SOUTH);

        add(utama);


        hitung.addActionListener(e -> hitungHPP());


        reset.addActionListener(e -> {

            namaProduk.setText("");
            jumlahProduksi.setText("");
            biayaTambahan.setText("");

            for (int i = 0; i < 3; i++) {
                namaBahan[i].setText("");
                jumlahBahan[i].setText("");
                hargaBahan[i].setText("");
            }

            hasilHPP.setText("Total HPP: Rp 0");
            hasilSatuan.setText("HPP per Produk: Rp 0");
        });
    }


    public void hitungHPP() {

        try {

            String produk = namaProduk.getText();

            double produksi = Double.parseDouble(
                    jumlahProduksi.getText()
            );

            double totalBahan = 0;

            // MODUL 2: PENGKONDISIAN

            if (produk.isEmpty() || produksi <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Nama produk dan jumlah produksi harus diisi!"
                );

                return;
            }

            if (biayaTambahan.getText().isEmpty()) {
                biayaTambahan.setText("0");
            }

            // Menghitung bahan baku

            for (int i = 0; i < 3; i++) {

                if (namaBahan[i].getText().isEmpty()
                        && jumlahBahan[i].getText().isEmpty()
                        && hargaBahan[i].getText().isEmpty()) {

                    continue;
                }

                if (namaBahan[i].getText().isEmpty()
                        || jumlahBahan[i].getText().isEmpty()
                        || hargaBahan[i].getText().isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Lengkapi data bahan nomor " + (i + 1)
                    );

                    return;
                }

                double jumlah = Double.parseDouble(
                        jumlahBahan[i].getText()
                );

                double harga = Double.parseDouble(
                        hargaBahan[i].getText()
                );

                if (jumlah <= 0 || harga < 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Jumlah harus lebih dari 0 dan harga tidak boleh negatif!"
                    );
                    return;
                }

                totalBahan += jumlah * harga;
            }

            double tambahan = Double.parseDouble(
                    biayaTambahan.getText()
            );

            if (tambahan < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Biaya tambahan tidak boleh negatif!"
                );
                return;
            }

            double total = totalBahan + tambahan;

            double perProduk = total / produksi;

            hasilHPP.setText(
                    "Total HPP: " + rupiah.format(total)
            );

            hasilSatuan.setText(
                    "HPP per Produk: " + rupiah.format(perProduk)
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Produk: " + produk +
                            "\nTotal HPP: " + rupiah.format(total) +
                            "\nHPP per Produk: " + rupiah.format(perProduk)
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan angka yang valid!"
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}