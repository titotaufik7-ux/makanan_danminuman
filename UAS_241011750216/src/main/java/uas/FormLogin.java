package uas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Form Login - UAS Java II (Tema 6: Menu Makanan & Minuman Kafe)
 * Klik 2x komponen di tab Design -> langsung lompat ke event handler-nya di tab Source.
 */
public class FormLogin extends javax.swing.JFrame {

    public FormLogin() {
        initComponents();
        setSize(460, 380);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        pnlBody = new javax.swing.JPanel();
        lblLogin = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        chkLihat = new javax.swing.JCheckBox();
        btnLogin = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Form Login");
        setResizable(false);
        getContentPane().setLayout(null);

        pnlHeader.setBackground(new java.awt.Color(111, 78, 55));
        pnlHeader.setLayout(null);

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlHeader.add(lblJudul);
        lblJudul.setBounds(0, 14, 450, 34);

        lblSub.setForeground(new java.awt.Color(250, 243, 233));
        lblSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlHeader.add(lblSub);
        lblSub.setBounds(0, 52, 450, 22);

        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(0, 0, 460, 95);

        pnlBody.setBackground(new java.awt.Color(250, 243, 233));
        pnlBody.setLayout(null);

        lblLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLogin.setForeground(new java.awt.Color(111, 78, 55));
        lblLogin.setText("LOGIN ADMIN");
        lblLogin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlBody.add(lblLogin);
        lblLogin.setBounds(0, 15, 450, 24);

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUsername.setForeground(new java.awt.Color(62, 39, 35));
        lblUsername.setText("Username");
        pnlBody.add(lblUsername);
        lblUsername.setBounds(55, 60, 90, 28);

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlBody.add(txtUsername);
        txtUsername.setBounds(150, 60, 250, 30);

        lblPassword.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPassword.setForeground(new java.awt.Color(62, 39, 35));
        lblPassword.setText("Password");
        pnlBody.add(lblPassword);
        lblPassword.setBounds(55, 105, 90, 28);

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });
        pnlBody.add(txtPassword);
        txtPassword.setBounds(150, 105, 250, 30);

        chkLihat.setBackground(new java.awt.Color(250, 243, 233));
        chkLihat.setText("Tampilkan password");
        chkLihat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkLihatActionPerformed(evt);
            }
        });
        pnlBody.add(chkLihat);
        chkLihat.setBounds(150, 142, 200, 24);

        btnLogin.setBackground(new java.awt.Color(46, 125, 50));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Login");
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        pnlBody.add(btnLogin);
        btnLogin.setBounds(150, 185, 120, 36);

        btnBatal.setBackground(new java.awt.Color(198, 40, 40));
        btnBatal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBatal.setForeground(new java.awt.Color(255, 255, 255));
        btnBatal.setText("Cancel");
        btnBatal.setFocusPainted(false);
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });
        pnlBody.add(btnBatal);
        btnBatal.setBounds(280, 185, 120, 36);

        getContentPane().add(pnlBody);
        pnlBody.setBounds(0, 95, 460, 255);
    }// </editor-fold>//GEN-END:initComponents

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        prosesLogin();
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void chkLihatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkLihatActionPerformed
        // centang = password terlihat, tidak dicentang = disamarkan
        txtPassword.setEchoChar(chkLihat.isSelected() ? (char) 0 : '*');
    }//GEN-LAST:event_chkLihatActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        prosesLogin();
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        int p = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar dari aplikasi?",
                "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (p == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_btnBatalActionPerformed

    /** Proses autentikasi ke tabel tb_login. */
    private void prosesLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password tidak boleh kosong!",
                    "Input Kosong", JOptionPane.WARNING_MESSAGE);
            (user.isEmpty() ? txtUsername : txtPassword).requestFocus();
            return;
        }

        String sql = "SELECT * FROM tb_login WHERE username = ? AND password = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login berhasil! Selamat datang, " + user + ".",
                            "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
                    new FormMenu(user).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Username atau password salah!",
                            "Login Gagal", JOptionPane.ERROR_MESSAGE);
                    txtPassword.setText("");
                    txtPassword.requestFocus();
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Koneksi database gagal!\nPastikan MySQL aktif dan nama database benar.\n\n" + e.getMessage(),
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnLogin;
    private javax.swing.JCheckBox chkLihat;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlBody;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
