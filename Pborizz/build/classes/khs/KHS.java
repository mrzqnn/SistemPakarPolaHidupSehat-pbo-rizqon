package khs;
import Form.frameUtama;

public class KHS {
    public static void main(String[] args) {
        // Seed data konsultasi awal (analog seed Budaya Bayan)
        PolaHidupSehat obj = new PolaHidupSehat();

        obj.inputJenisKelamin("Wanita");
        obj.inputBeratBadan(70);
        obj.inputTinggiBadan(155);
        obj.inputUsia(22);
        obj.inputAktivitasFisik("Sedang");
        obj.simpanData("Cherly Christiani");

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frameUtama().setVisible(true);
            }
        });

        NilaiKuesioner hasilTest = new NilaiKuesioner();
        hasilTest.inputNilaiTampilan(4.5);
        hasilTest.inputNilaiInformasi(4.2);
        hasilTest.inputNilaiFungsional(4.0);

        System.out.println("Nilai Akhir: " + hasilTest.nilaiAkhir());
        System.out.println("Status Kelayakan: " + hasilTest.statusKelayakan());
    }
}
