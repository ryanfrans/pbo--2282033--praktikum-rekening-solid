public class Deposito extends Rekening implements BerBunga {
    private double sukuBunga;

    public Deposito(int nomor, String pemilik, int saldo, double sukuBunga) {
        super(nomor, pemilik, saldo);
        this.sukuBunga = sukuBunga;
    }

    /*
     * Hasil percobaan LSP sebelum diperbaiki:
     * Exception in thread "main" java.lang.UnsupportedOperationException: Deposito tidak bisa ditarik
     *     at Deposito.tarik(Deposito.java:18)
     *     at ProsesAkhirBulan.autodebet(ProsesAkhirBulan.java:28)
     *     at BankSolid.main(BankSolid.java:24)
     */
    @Override
    public boolean tarik(int jumlah) {
        return false;
    }

    @Override
    public int biayaAdmin() {
        return 0;
    }

    @Override
    public int hitungBunga() {
        return (int) (getSaldo() * (sukuBunga / 100.0));
    }

    @Override
    public String keterangan() {
        return String.format("Deposito, bunga %.1f%% per bulan", sukuBunga);
    }
}