public class ProsesAkhirBulan {

    private String formatRupiah(int nominal) {
        return "Rp" + String.format("%,d", nominal).replace(',', '.');
    }

    public void potongBiayaAdmin(Rekening[] semua) {
        for (Rekening r : semua) {
            int admin = r.biayaAdmin();
            if (admin > 0) {
                r.tarik(admin);
            }
            System.out.printf("%d biaya admin  : %s%n", r.getNomor(), formatRupiah(admin));
        }
    }

    public void tambahBunga(BerBunga[] berbunga) {
        for (BerBunga b : berbunga) {
            int bunga = b.hitungBunga();
            Rekening r = (Rekening) b;
            r.setor(bunga);
            System.out.printf("%d bunga        : %s%n", r.getNomor(), formatRupiah(bunga));
        }
    }

    public void autodebet(Rekening[] semua, int jumlah) {
        for (Rekening r : semua) {
            boolean berhasil = r.tarik(jumlah);
            String status = berhasil ? formatRupiah(jumlah) : "gagal";
            System.out.printf("%d autodebet    : %s%n", r.getNomor(), status);
        }
    }
}