public class Tabungan extends Rekening implements BerBunga {
    private double sukuBunga; // dalam persen, misal 2.5

    public Tabungan(int nomor, String pemilik, int saldo, double sukuBunga) {
        super(nomor, pemilik, saldo);
        this.sukuBunga = sukuBunga;
    }

    @Override
    public int biayaAdmin() {
        // Sesuai contoh output: saldo 1.000.000 -> Rp0, saldo 300.000 -> Rp5.000
        return getSaldo() >= 500000 ? 0 : 5000;
    }

    @Override
    public int hitungBunga() {
        return (int) (getSaldo() * (sukuBunga / 100.0));
    }

    @Override
    public String keterangan() {
        return String.format("Tabungan, bunga %.1f%% per bulan", sukuBunga);
    }
}