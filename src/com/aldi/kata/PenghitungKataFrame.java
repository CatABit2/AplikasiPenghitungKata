package com.aldi.kata;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PenghitungKataFrame extends javax.swing.JFrame {

    public PenghitungKataFrame() {
        initComponents();
        setLocationRelativeTo(null);

        // placeholder
        setPlaceholder(tfCari, "kata yang dicari");

        // document listener (realtime)
        DocumentListener dl = new DocumentListener() {
            private void go() {
                if (cbRealtime.isSelected()) {
                    tampilkanHasil(taInput.getText());
                }
            }
            @Override public void insertUpdate(DocumentEvent e) { go(); }
            @Override public void removeUpdate(DocumentEvent e) { go(); }
            @Override public void changedUpdate(DocumentEvent e) { go(); }
        };
        taInput.getDocument().addDocumentListener(dl);

        // tombol Hitung
        btnHitung.addActionListener(e -> {
            String teks = taInput.getText();
            tampilkanHasil(teks);
        });

        // toggle realtime
        cbRealtime.addActionListener(e -> {
            if (cbRealtime.isSelected()) {
                tampilkanHasil(taInput.getText());
            }
        });

        // cari kata
        btnCari.addActionListener(e -> {
            String teks = taInput.getText();
            String q = getTextSafe(tfCari).trim();
            int n = hitungKemunculanKata(teks, q);
            lblJumlahTemuan.setText("Temuan: " + n);

            if (n > 0) {
                Matcher m = Pattern
                        .compile("\\b" + Pattern.quote(q) + "\\b", Pattern.CASE_INSENSITIVE)
                        .matcher(teks);
                if (m.find()) {
                    taInput.requestFocus();
                    taInput.select(m.start(), m.end());
                }
            }
        });

        // simpan ke file
        btnSimpan.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Simpan hasil");
            fc.setSelectedFile(new File("hasil_penghitungan.txt"));
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                String teks = taInput.getText();
                String out = new StringBuilder()
                        .append("=== TEKS ===\n").append(teks).append("\n\n")
                        .append("=== HASIL ===\n")
                        .append(lblKata.getText()).append('\n')
                        .append(lblKarakter.getText()).append('\n')
                        .append(lblKalimat.getText()).append('\n')
                        .append(lblParagraf.getText()).append('\n')
                        .append(lblJumlahTemuan.getText()).append('\n')
                        .toString();
                try (BufferedWriter w = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
                    w.write(out);
                    JOptionPane.showMessageDialog(this, "Tersimpan: " + f.getAbsolutePath());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Gagal simpan: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // ================== HELPER LOGIC ==================

    private void tampilkanHasil(String teks) {
        lblKata.setText("Kata: " + hitungKata(teks));
        lblKarakter.setText("Karakter: " + hitungKarakter(teks));
        lblKalimat.setText("Kalimat: " + hitungKalimat(teks));
        lblParagraf.setText("Paragraf: " + hitungParagraf(teks));

        String q = getTextSafe(tfCari).trim();
        if (!q.isEmpty()) {
            lblJumlahTemuan.setText("Temuan: " + hitungKemunculanKata(teks, q));
        } else {
            lblJumlahTemuan.setText("Temuan: 0");
        }
    }

    private static int hitungKata(String s) {
        if (s == null) return 0;
        s = s.trim();
        if (s.isEmpty()) return 0;
        // pisah di non huruf/angka
        String[] parts = s.split("[^\\p{L}\\p{Nd}]+");
        int n = 0;
        for (String p : parts) if (!p.isEmpty()) n++;
        return n;
    }

    private static int hitungKarakter(String s) {
        return s == null ? 0 : s.length();
    }

    private static int hitungKalimat(String s) {
        if (s == null) return 0;
        s = s.trim();
        if (s.isEmpty()) return 0;
        String[] parts = s.split("(?<=[.!?])\\s+|\n{2,}");
        int n = 0;
        for (String p : parts) if (!p.trim().isEmpty()) n++;
        return n;
    }

    private static int hitungParagraf(String s) {
        if (s == null) return 0;
        s = s.trim();
        if (s.isEmpty()) return 0;
        String[] parts = s.split("(\\r?\\n){2,}");
        int n = 0;
        for (String p : parts) if (!p.trim().isEmpty()) n++;
        return n;
    }

    private static int hitungKemunculanKata(String teks, String kata) {
        if (teks == null || kata == null) return 0;
        kata = kata.trim();
        if (kata.isEmpty()) return 0;
        Matcher m = Pattern
                .compile("\\b" + Pattern.quote(kata) + "\\b", Pattern.CASE_INSENSITIVE)
                .matcher(teks);
        int c = 0;
        while (m.find()) c++;
        return c;
    }

    // placeholder kecil
    private void setPlaceholder(JTextField tf, String hint) {
        tf.setForeground(java.awt.Color.GRAY);
        tf.setText(hint);
        tf.putClientProperty("ph", Boolean.TRUE);

        tf.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override public void focusGained(java.awt.event.FocusEvent e) {
                if (Boolean.TRUE.equals(tf.getClientProperty("ph"))) {
                    tf.setText("");
                    tf.setForeground(java.awt.Color.BLACK);
                    tf.putClientProperty("ph", Boolean.FALSE);
                }
            }
            @Override public void focusLost(java.awt.event.FocusEvent e) {
                if (tf.getText().trim().isEmpty()) {
                    tf.setText(hint);
                    tf.setForeground(java.awt.Color.GRAY);
                    tf.putClientProperty("ph", Boolean.TRUE);
                }
            }
        });
    }

    private String getTextSafe(JTextField tf) {
        Object ph = tf.getClientProperty("ph");
        return Boolean.TRUE.equals(ph) ? "" : tf.getText();
    }

    // ================== INIT UI (NetBeans style) ==================
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        spInput = new javax.swing.JScrollPane();
        taInput = new javax.swing.JTextArea();
        btnHitung = new javax.swing.JButton();
        cbRealtime = new javax.swing.JCheckBox();
        jPanel1 = new javax.swing.JPanel();
        lblKarakter = new javax.swing.JLabel();
        lblKata = new javax.swing.JLabel();
        lblParagraf = new javax.swing.JLabel();
        lblKalimat = new javax.swing.JLabel();
        tfCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        lblJumlahTemuan = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setBackground(new java.awt.Color(0, 0, 0));
        lblJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJudul.setText("Aplikasi Penghitung Kata");

        taInput.setColumns(20);
        taInput.setLineWrap(true);
        taInput.setRows(5);
        taInput.setWrapStyleWord(true);
        spInput.setViewportView(taInput);

        btnHitung.setText("Hitung");

        cbRealtime.setText("Hitung realtime");

        lblKarakter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKarakter.setText("Karakter: 0");

        lblKata.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKata.setText("Kata: 0");

        lblParagraf.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblParagraf.setText("Paragraf: 0");

        lblKalimat.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKalimat.setText("Kalimat: 0");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKata, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKalimat))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblKarakter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblParagraf, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(lblKata, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblParagraf, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKalimat, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        tfCari.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        tfCari.setText("Kata yang dicari");

        btnCari.setText("Cari");

        lblJumlahTemuan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJumlahTemuan.setText("Temuan: 0");

        btnSimpan.setText("Simpan ke File…");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(spInput, javax.swing.GroupLayout.Alignment.LEADING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfCari, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                            .addComponent(btnHitung, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbRealtime)
                            .addComponent(btnCari, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblJumlahTemuan, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(0, 106, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbRealtime, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfCari)
                            .addComponent(btnCari, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblJumlahTemuan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(spInput, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PenghitungKataFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JCheckBox cbRealtime;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlahTemuan;
    private javax.swing.JLabel lblKalimat;
    private javax.swing.JLabel lblKarakter;
    private javax.swing.JLabel lblKata;
    private javax.swing.JLabel lblParagraf;
    private javax.swing.JScrollPane spInput;
    private javax.swing.JTextArea taInput;
    private javax.swing.JTextField tfCari;
    // End of variables declaration//GEN-END:variables
}
