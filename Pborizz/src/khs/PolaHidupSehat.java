package khs;
import java.util.ArrayList;
import javax.swing.JOptionPane;

// Kelas domain Sistem Pakar Pola Hidup Sehat (metode Forward Chaining).
// Analog dengan BudayaBayan: extends NilaiKuesioner, berisi ArrayList data,
// method inputXxx / listData / getIndexData / cariData.
public class PolaHidupSehat extends NilaiKuesioner {
    private String jenisKelamin, aktivitasFisik;
    private double beratBadan, tinggiBadan;
    private int usia;

    private ArrayList<String> dataNama;
    private ArrayList<String> dataStatus;
    private ArrayList<Double> dataIMT;
    private ArrayList<Double> dataKalori;

    public PolaHidupSehat(){
        this.dataNama = new ArrayList<>();
        this.dataStatus = new ArrayList<>();
        this.dataIMT = new ArrayList<>();
        this.dataKalori = new ArrayList<>();
    }

    public PolaHidupSehat(String jk, double bb, double tb, int usia, String aktivitas){
        this();
        this.jenisKelamin = jk;
        this.beratBadan = bb;
        this.tinggiBadan = tb;
        this.usia = usia;
        this.aktivitasFisik = aktivitas;
    }

    // ===== Input faktor penunjang (pola sama dgn inputKodeTradisi dll) =====
    public void inputJenisKelamin(String jk){ this.jenisKelamin = jk; }
    public void inputBeratBadan(double bb){ this.beratBadan = bb; }
    public void inputTinggiBadan(double tb){ this.tinggiBadan = tb; }
    public void inputUsia(int u){ this.usia = u; }
    public void inputAktivitasFisik(String a){ this.aktivitasFisik = a; }

    public String getJenisKelamin(){ return jenisKelamin; }
    public double getBeratBadan(){ return beratBadan; }
    public double getTinggiBadan(){ return tinggiBadan; }
    public int getUsia(){ return usia; }
    public String getAktivitasFisik(){ return aktivitasFisik; }

    // ===== Perhitungan IMT (rumus jurnal: bb / (tb_meter^2)) =====
    public double hitungIMT(){
        double tbMeter = this.tinggiBadan / 100.0;
        return this.beratBadan / (tbMeter * tbMeter);
    }

    // ===== Kaidah status berat badan (basis pengetahuan) =====
    public String statusBeratBadan(){
        double imt = hitungIMT();
        if (imt < 18.5) return "Kekurangan Berat Badan (Kurus)";
        else if (imt < 25) return "Berat Badan Normal";
        else if (imt < 30) return "Kelebihan Berat Badan (Gemuk)";
        else return "Obesitas";
    }

    // ===== Kebutuhan kalori (Harris-Benedict + faktor aktivitas) =====
    public double kebutuhanKaloriBasal(){
        if (this.jenisKelamin != null && this.jenisKelamin.equalsIgnoreCase("Pria")){
            return 66 + (13.7 * beratBadan) + (5 * tinggiBadan) - (6.8 * usia);
        } else {
            return 655 + (9.6 * beratBadan) + (1.8 * tinggiBadan) - (4.7 * usia);
        }
    }

    public double faktorAktivitas(){
        if (this.aktivitasFisik == null) return 1.2;
        switch (this.aktivitasFisik){
            case "Jarang Bergerak": return 1.2;
            case "Ringan": return 1.375;
            case "Sedang": return 1.55;
            case "Berat": return 1.725;
            default: return 1.2;
        }
    }

    public double kebutuhanKalori(){
        return kebutuhanKaloriBasal() * faktorAktivitas();
    }

    // ===== Forward Chaining: penelusuran fakta -> kesimpulan/rekomendasi =====
    public String rekomendasi(){
        double imt = hitungIMT();
        long kalori = Math.round(kebutuhanKalori());
        String rek;
        if (imt < 18.5){
            rek = "Fakta: IMT < 18,5 (Kurus).\n"
                + "Rekomendasi: Tambah asupan kalori di atas " + kalori + " kkal/hari,\n"
                + "perbanyak protein & karbohidrat kompleks, olahraga pembentukan otot.";
        } else if (imt < 25){
            rek = "Fakta: 18,5 <= IMT < 25 (Normal).\n"
                + "Rekomendasi: Pertahankan asupan sekitar " + kalori + " kkal/hari,\n"
                + "jaga pola makan seimbang & aktivitas fisik rutin.";
        } else if (imt < 30){
            rek = "Fakta: 25 <= IMT < 30 (Gemuk).\n"
                + "Rekomendasi: Kurangi asupan di bawah " + kalori + " kkal/hari,\n"
                + "batasi gula & gorengan, tingkatkan aktivitas fisik.";
        } else {
            rek = "Fakta: IMT >= 30 (Obesitas).\n"
                + "Rekomendasi: Terapkan defisit kalori terkontrol dari " + kalori + " kkal/hari,\n"
                + "konsultasi ahli gizi, lakukan olahraga kardio teratur.";
        }
        return rek;
    }

    // ===== Penyimpanan data konsultasi (pola sama dgn list tradisi) =====
    public void simpanData(String nama){
        this.dataNama.add(nama);
        this.dataStatus.add(statusBeratBadan());
        this.dataIMT.add(hitungIMT());
        this.dataKalori.add(kebutuhanKalori());
    }

    public ArrayList<String> listDataNama(){ return this.dataNama; }
    public ArrayList<String> listDataStatus(){ return this.dataStatus; }
    public ArrayList<Double> listDataIMT(){ return this.dataIMT; }
    public ArrayList<Double> listDataKalori(){ return this.dataKalori; }

    public int getIndexData(String nama){
        int index = this.dataNama.indexOf(nama);
        if (index < 0){
            JOptionPane.showMessageDialog(null, "Data Konsultasi Tidak Ditemukan");
        }
        return index;
    }

    public void cariDataKonsultasi(String nama){
        int index = getIndexData(nama);
        if (index >= 0){
            String pesan = "Nama: " + nama + "\n"
                + "IMT: " + String.format("%.1f", this.dataIMT.get(index)) + "\n"
                + "Status: " + this.dataStatus.get(index) + "\n"
                + "Kebutuhan Kalori: " + Math.round(this.dataKalori.get(index)) + " kkal/hari";
            JOptionPane.showMessageDialog(null, pesan);
        }
    }
}
