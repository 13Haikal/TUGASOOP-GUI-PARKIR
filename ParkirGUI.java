package ParkirGUI;

import java.awt.*;
import java.awt.event.*;

public class ParkirGUI extends TransaksiParkir implements Pembayaran {

    Frame frame;

    TextField txtNama;
    TextField txtJenis;
    TextField txtNopol;
    TextField txtDurasi;
    TextField txtHarga;

    TextArea txtHasil;

    Button btnProses;
    Button btnReset;
    Button btnKeluar;

    ParkirGUI() {

        super("");

        frame = new Frame("Aplikasi Parkir Kendaraan");

        Label lblJudul  = new Label("=== SISTEM PARKIR KENDARAAN ===");
        Label lblNama   = new Label("Nama Pemilik");
        Label lblJenis  = new Label("Jenis Kendaraan");
        Label lblNopol  = new Label("Nomor Polisi");
        Label lblDurasi = new Label("Durasi (jam)");
        Label lblHarga  = new Label("Harga per Jam");

        txtNama   = new TextField();
        txtJenis  = new TextField();
        txtNopol  = new TextField();
        txtDurasi = new TextField();
        txtHarga  = new TextField();

        txtHasil = new TextArea();

        btnProses = new Button("Proses");
        btnReset  = new Button("Reset");
        btnKeluar = new Button("Keluar");

        // --- Layout ---
        lblJudul.setBounds(80, 20, 280, 25);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 13));

        lblNama.setBounds(50, 65, 130, 25);
        txtNama.setBounds(190, 65, 180, 25);

        lblJenis.setBounds(50, 105, 130, 25);
        txtJenis.setBounds(190, 105, 180, 25);

        lblNopol.setBounds(50, 145, 130, 25);
        txtNopol.setBounds(190, 145, 180, 25);

        lblDurasi.setBounds(50, 185, 130, 25);
        txtDurasi.setBounds(190, 185, 180, 25);

        lblHarga.setBounds(50, 225, 130, 25);
        txtHarga.setBounds(190, 225, 180, 25);

        btnProses.setBounds(50,  275, 100, 35);
        btnReset.setBounds(165,  275, 100, 35);
        btnKeluar.setBounds(280, 275, 100, 35);

        txtHasil.setBounds(50, 330, 330, 160);

        // --- Add to Frame ---
        frame.add(lblJudul);

        frame.add(lblNama);
        frame.add(txtNama);

        frame.add(lblJenis);
        frame.add(txtJenis);

        frame.add(lblNopol);
        frame.add(txtNopol);

        frame.add(lblDurasi);
        frame.add(txtDurasi);

        frame.add(lblHarga);
        frame.add(txtHarga);

        frame.add(btnProses);
        frame.add(btnReset);
        frame.add(btnKeluar);

        frame.add(txtHasil);

        // EVENT BUTTON PROSES
        btnProses.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                prosesParkir();
            }
        });

        // EVENT BUTTON RESET
        btnReset.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                resetForm();
            }
        });

        // EVENT BUTTON KELUAR
        btnKeluar.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                frame.dispose();
            }
        });

        // EVENT CLOSE WINDOW
        frame.addWindowListener(new WindowAdapter() {

            public void windowClosing(WindowEvent e) {

                frame.dispose();
            }
        });

        frame.setSize(430, 530);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    // IMPLEMENT ABSTRACT METHOD
    int hitungTotal(int durasi, int hargaPerJam) {

        return durasi * hargaPerJam;
    }

    // IMPLEMENT INTERFACE
    public void prosesBayar() {

        txtHasil.append("\nMetode Bayar    : Tunai / QRIS");
        txtHasil.append("\nStatus Bayar    : Berhasil");
        txtHasil.append("\n------------------------------");
        txtHasil.append("\nTerima kasih telah menggunakan");
        txtHasil.append("\nlayanan parkir kami!");
    }

    // METHOD PROSES PARKIR
    void prosesParkir() {

        try {
            namaPemilik = txtNama.getText().trim();
            String jenis  = txtJenis.getText().trim();
            String nopol  = txtNopol.getText().trim().toUpperCase();
            int durasi    = Integer.parseInt(txtDurasi.getText().trim());
            int harga     = Integer.parseInt(txtHarga.getText().trim());

            if (namaPemilik.isEmpty() || jenis.isEmpty() || nopol.isEmpty()) {
                txtHasil.setText("ERROR: Semua field harus diisi!");
                return;
            }

            // OBJECT INNER CLASS
            DetailParkir detail = new DetailParkir(jenis, nopol, durasi, harga);

            int total = hitungTotal(durasi, harga);

            txtHasil.setText("====== STRUK PARKIR ======\n");
            txtHasil.append(detail.tampilDetail());
            txtHasil.append("\n------------------------------");
            txtHasil.append("\nTotal Bayar     : Rp" + total);

            prosesBayar();

        } catch (NumberFormatException ex) {
            txtHasil.setText("ERROR: Durasi dan Harga harus berupa angka!");
        }
    }

    // METHOD RESET FORM
    void resetForm() {

        txtNama.setText("");
        txtJenis.setText("");
        txtNopol.setText("");
        txtDurasi.setText("");
        txtHarga.setText("");
        txtHasil.setText("");
    }

    public static void main(String[] args) {

        new ParkirGUI();
    }
}
