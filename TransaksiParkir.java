package ParkirGUI;

public abstract class TransaksiParkir {

    String namaPemilik;

    TransaksiParkir(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }

    // ABSTRACT METHOD
    abstract int hitungTotal(int durasi, int hargaPerJam);

    // INNER CLASS
    class DetailParkir {

        String jenisKendaraan;
        String nomorPolisi;
        int durasi;
        int hargaPerJam;

        DetailParkir(String jenisKendaraan, String nomorPolisi, int durasi, int hargaPerJam) {

            this.jenisKendaraan = jenisKendaraan;
            this.nomorPolisi    = nomorPolisi;
            this.durasi         = durasi;
            this.hargaPerJam    = hargaPerJam;
        }

        String tampilDetail() {

            return "Nama Pemilik    : " + namaPemilik +
                   "\nJenis Kendaraan : " + jenisKendaraan +
                   "\nNomor Polisi    : " + nomorPolisi +
                   "\nDurasi Parkir   : " + durasi + " jam" +
                   "\nHarga / Jam     : Rp" + hargaPerJam;
        }
    }
}
