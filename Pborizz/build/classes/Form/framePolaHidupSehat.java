package Form;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import khs.PolaHidupSehat;

// Form input faktor penunjang + hasil rekomendasi (Forward Chaining).
// Analog frameBudayaBayan: JTable + DefaultTableModel + txt fields + btnTambah + tampilData().
public class framePolaHidupSehat extends javax.swing.JFrame {
    PolaHidupSehat obj;

    private JTextField txtNama, txtBerat, txtTinggi, txtUsia;
    private JComboBox<String> cmbJenisKelamin, cmbAktivitas;
    private JButton btnHitung, btnCari;
    private JTextArea areaHasil;
    private JTable tabelData;
    private JScrollPane jScrollPane1;
    private JLabel l1,l2,l3,l4,l5,l6;

    public framePolaHidupSehat() {
        initComponents();
        obj = new PolaHidupSehat();
        setLocationRelativeTo(null);

        obj.inputJenisKelamin("Wanita");
        obj.inputBeratBadan(70);
        obj.inputTinggiBadan(155);
        obj.inputUsia(22);
        obj.inputAktivitasFisik("Sedang");
        obj.simpanData("Cherly Christiani");

        tampilData();
    }

    private void tampilData(){
        DefaultTableModel modelKolom = new DefaultTableModel();
        modelKolom.addColumn("Nama");
        modelKolom.addColumn("IMT");
        modelKolom.addColumn("Status Berat Badan");
        modelKolom.addColumn("Kebutuhan Kalori");

        for (int i = 0; i < obj.listDataNama().size(); i++) {
            Object[] barisData = {
                obj.listDataNama().get(i),
                String.format("%.1f", obj.listDataIMT().get(i)),
                obj.listDataStatus().get(i),
                Math.round(obj.listDataKalori().get(i)) + " kkal"
            };
            modelKolom.addRow(barisData);
        }
        tabelData.setModel(modelKolom);
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Konsultasi Pola Hidup Sehat");
        setSize(640, 520);
        getContentPane().setLayout(null);

        l1 = new JLabel("Nama");        l1.setBounds(20, 20, 110, 25); add(l1);
        txtNama = new JTextField();     txtNama.setBounds(140, 20, 180, 25); add(txtNama);

        l2 = new JLabel("Jenis Kelamin"); l2.setBounds(20, 55, 110, 25); add(l2);
        cmbJenisKelamin = new JComboBox<>(new String[]{"Pria", "Wanita"});
        cmbJenisKelamin.setBounds(140, 55, 180, 25); add(cmbJenisKelamin);

        l3 = new JLabel("Berat Badan (kg)"); l3.setBounds(20, 90, 110, 25); add(l3);
        txtBerat = new JTextField();    txtBerat.setBounds(140, 90, 180, 25); add(txtBerat);

        l4 = new JLabel("Tinggi Badan (cm)"); l4.setBounds(20, 125, 120, 25); add(l4);
        txtTinggi = new JTextField();   txtTinggi.setBounds(140, 125, 180, 25); add(txtTinggi);

        l5 = new JLabel("Usia (tahun)");  l5.setBounds(20, 160, 110, 25); add(l5);
        txtUsia = new JTextField();     txtUsia.setBounds(140, 160, 180, 25); add(txtUsia);

        l6 = new JLabel("Aktivitas Fisik"); l6.setBounds(20, 195, 110, 25); add(l6);
        cmbAktivitas = new JComboBox<>(new String[]{"Jarang Bergerak", "Ringan", "Sedang", "Berat"});
        cmbAktivitas.setBounds(140, 195, 180, 25); add(cmbAktivitas);

        btnHitung = new JButton("Hitung & Rekomendasi");
        btnHitung.setBounds(20, 235, 200, 30); add(btnHitung);
        btnCari = new JButton("Cari Data");
        btnCari.setBounds(230, 235, 90, 30); add(btnCari);

        areaHasil = new JTextArea();
        areaHasil.setEditable(false);
        areaHasil.setLineWrap(true);
        areaHasil.setWrapStyleWord(true);
        JScrollPane spHasil = new JScrollPane(areaHasil);
        spHasil.setBounds(340, 20, 270, 245); add(spHasil);

        tabelData = new JTable();
        jScrollPane1 = new JScrollPane(tabelData);
        jScrollPane1.setBounds(20, 285, 590, 180); add(jScrollPane1);

        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                try {
                    obj.inputJenisKelamin((String) cmbJenisKelamin.getSelectedItem());
                    obj.inputBeratBadan(Double.parseDouble(txtBerat.getText()));
                    obj.inputTinggiBadan(Double.parseDouble(txtTinggi.getText()));
                    obj.inputUsia(Integer.parseInt(txtUsia.getText()));
                    obj.inputAktivitasFisik((String) cmbAktivitas.getSelectedItem());

                    String hasil = "=== HASIL KONSULTASI ===\n"
                        + "IMT: " + String.format("%.1f", obj.hitungIMT()) + "\n"
                        + "Status: " + obj.statusBeratBadan() + "\n"
                        + "Kebutuhan Kalori: " + Math.round(obj.kebutuhanKalori()) + " kkal/hari\n\n"
                        + obj.rekomendasi();
                    areaHasil.setText(hasil);

                    String nama = txtNama.getText().isEmpty() ? "Pengguna" : txtNama.getText();
                    obj.simpanData(nama);
                    tampilData();
                } catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(null, "Input berat / tinggi / usia harus berupa angka.");
                }
            }
        });

        btnCari.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                obj.cariDataKonsultasi(txtNama.getText());
            }
        });
    }
}
