public abstract class Rekening {
    private int nomor;
    private String pemilik;
    private int saldo;

    public Rekening(int nomor, String pemilik, int saldo) {
        this.nomor = nomor;
        this.pemilik = pemilik;
        this.saldo = saldo;
    }

    public int getNomor() {
        return nomor;
    }

    public String getPemilik() {
        return pemilik;
    }

    public int getSaldo() {
        return saldo;
    }

    protected void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public void setor(int jumlah) {
        if (jumlah > 0) {
            this.saldo += jumlah;
        }
    }


    public boolean tarik(int jumlah) {
        if (jumlah > 0 && this.saldo >= jumlah) {
            this.saldo -= jumlah;
            return true;
        }
        return false;
    }

    public abstract int biayaAdmin();

    public abstract String keterangan();
}