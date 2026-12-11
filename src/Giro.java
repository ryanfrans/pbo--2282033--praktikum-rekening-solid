public class Giro extends Rekening {
    private int batasOverdraft;

    public Giro(int nomor, String pemilik, int saldo, int batasOverdraft) {
        super(nomor, pemilik, saldo);
        this.batasOverdraft = batasOverdraft;
    }

    @Override
    public boolean tarik(int jumlah) {
        if (jumlah > 0 && (getSaldo() + batasOverdraft) >= jumlah) {
            setSaldo(getSaldo() - jumlah);
            return true;
        }
        return false;
    }

    @Override
    public int biayaAdmin() {
        return 15000;
    }

    @Override
    public String keterangan() {
        return String.format("Giro, batas overdraft Rp%,d", batasOverdraft).replace(',', '.');
    }
}