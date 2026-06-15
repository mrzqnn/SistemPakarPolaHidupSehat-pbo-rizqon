package Form;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import khs.Admin;

// Kelola Admin. Analog frameBudayaBayan (JTable + tambah + cari).
public class frameAdmin extends javax.swing.JFrame {
    Admin obj;

    private JTextField txtUsername, txtNama;
    private JButton btnTambah, btnCari;
    private JTable tabelAdmin;
    private JScrollPane jScrollPane1;
    private JLabel jLabel1, jLabel2;

    public frameAdmin(){
        initComponents();
        obj = new Admin();
        setLocationRelativeTo(null);

        obj.inputUsername("admin");
        obj.inputNamaAdmin("Administrator");
        tampilDataAdmin();
    }

    private void tampilDataAdmin(){
        DefaultTableModel modelKolom = new DefaultTableModel();
        modelKolom.addColumn("Username");
        modelKolom.addColumn("Nama Admin");
        for (int i = 0; i < obj.listDataUsername().size(); i++) {
            Object[] barisData = { obj.listDataUsername().get(i), obj.listDataNama().get(i) };
            modelKolom.addRow(barisData);
        }
        tabelAdmin.setModel(modelKolom);
    }

    private void initComponents(){
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Admin");
        setSize(480, 360);
        getContentPane().setLayout(null);

        jLabel1 = new JLabel("Username"); jLabel1.setBounds(20, 20, 90, 25); add(jLabel1);
        txtUsername = new JTextField();   txtUsername.setBounds(120, 20, 160, 25); add(txtUsername);

        jLabel2 = new JLabel("Nama Admin"); jLabel2.setBounds(20, 55, 90, 25); add(jLabel2);
        txtNama = new JTextField();       txtNama.setBounds(120, 55, 160, 25); add(txtNama);

        btnTambah = new JButton("Tambah Data"); btnTambah.setBounds(300, 20, 150, 25); add(btnTambah);
        btnCari = new JButton("Cari Data");     btnCari.setBounds(300, 55, 150, 25); add(btnCari);

        tabelAdmin = new JTable();
        jScrollPane1 = new JScrollPane(tabelAdmin);
        jScrollPane1.setBounds(20, 100, 430, 210); add(jScrollPane1);

        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                obj.inputUsername(txtUsername.getText());
                obj.inputNamaAdmin(txtNama.getText());
                tampilDataAdmin();
                txtUsername.setText("");
                txtNama.setText("");
            }
        });

        btnCari.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                obj.cariDataAdmin(txtUsername.getText());
            }
        });
    }
}
