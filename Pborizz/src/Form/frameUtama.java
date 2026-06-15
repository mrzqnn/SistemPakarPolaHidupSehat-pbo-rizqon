package Form;

public class frameUtama extends javax.swing.JFrame {

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;

    public frameUtama() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Pakar Pola Hidup Sehat");

        jButton1.setText("Form Konsultasi Pola Hidup Sehat");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new framePolaHidupSehat().setVisible(true);
            }
        });

        jButton2.setText("Form Kelola Admin");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new frameAdmin().setVisible(true);
            }
        });

        javax.swing.GroupLayout layout =
            new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(
                layout.createSequentialGroup()
                    .addGap(100, 100, 100)
                    .addGroup(
                        layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING,
                            false
                        )
                        .addComponent(
                            jButton1,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            250,
                            Short.MAX_VALUE
                        )
                        .addComponent(
                            jButton2,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            Short.MAX_VALUE
                        )
                    )
                    .addContainerGap(100, Short.MAX_VALUE)
            )
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(
                layout.createSequentialGroup()
                    .addGap(80, 80, 80)
                    .addComponent(
                        jButton1,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        40,
                        javax.swing.GroupLayout.PREFERRED_SIZE
                    )
                    .addGap(30, 30, 30)
                    .addComponent(
                        jButton2,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        40,
                        javax.swing.GroupLayout.PREFERRED_SIZE
                    )
                    .addContainerGap(110, Short.MAX_VALUE)
            )
        );

        pack();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frameUtama().setVisible(true);
            }
        });
    }
}
