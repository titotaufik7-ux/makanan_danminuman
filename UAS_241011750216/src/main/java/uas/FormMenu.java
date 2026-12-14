package uas;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.DefaultJasperReportsContext;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

/**
 * Form Input Data Menu Kafe - UAS Java II (Tema 6: tb_menu)
 * Klik 2x tombol/komponen di tab Design -> lompat ke event handler-nya di tab Source.
 */
public class FormMenu extends javax.swing.JFrame {

    private DefaultTableModel model;
    private final SimpleDateFormat fmtTanggal = new SimpleDateFormat("yyyy-MM-dd");

    public FormMenu() {
        this("admin");
    }

    public FormMenu(String username) {
        initComponents();
        setSize(1100, 650);
        setLocationRelativeTo(null);
        lblUser.setText("Login sebagai: " + username);
        siapkanTabel();
        tampilData("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpSajian = new javax.swing.ButtonGroup();
        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        pnlForm = new javax.swing.JPanel();
        lblFormTitle = new javax.swing.JLabel();
        lblKode = new javax.swing.JLabel();
        txtKode = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblKategori = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        lblSajian = new javax.swing.JLabel();
        rdoPanas = new javax.swing.JRadioButton();
        rdoDingin = new javax.swing.JRadioButton();
        lblHarga = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        lblStok = new javax.swing.JLabel();
        txtStok = new javax.swing.JTextField();
        lblTanggal = new javax.swing.JLabel();
        dcTanggal = new com.toedter.calendar.JDateChooser();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblDeskripsi = new javax.swing.JLabel();
        spDeskripsi = new javax.swing.JScrollPane();
        taDeskripsi = new javax.swing.JTextArea();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        pnlTabel = new javax.swing.JPanel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCetak = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        spTabel = new javax.swing.JScrollPane();
        tblMenu = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Form Input Data Menu Kafe");
        setResizable(false);
        getContentPane().setLayout(null);

        pnlHeader.setBackground(new java.awt.Color(62, 39, 35));
        pnlHeader.setLayout(null);

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setText("Menu Makanan & Minuman");
        pnlHeader.add(lblJudul);
        lblJudul.setBounds(20, 7, 760, 30);

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblSub.setForeground(new java.awt.Color(250, 243, 233));
        pnlHeader.add(lblSub);
        lblSub.setBounds(20, 37, 600, 18);

        lblUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUser.setForeground(new java.awt.Color(250, 243, 233));
        lblUser.setText("Login sebagai: admin");
        lblUser.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pnlHeader.add(lblUser);
        lblUser.setBounds(760, 22, 300, 22);

        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(0, 0, 1100, 60);

        pnlForm.setBackground(new java.awt.Color(250, 243, 233));
        pnlForm.setLayout(null);

        lblFormTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblFormTitle.setForeground(new java.awt.Color(111, 78, 55));
        lblFormTitle.setText("FORM INPUT MENU");
        pnlForm.add(lblFormTitle);
        lblFormTitle.setBounds(15, 10, 330, 26);

        lblKode.setForeground(new java.awt.Color(62, 39, 35));
        lblKode.setText("Kode Menu");
        pnlForm.add(lblKode);
        lblKode.setBounds(15, 50, 105, 28);
        pnlForm.add(txtKode);
        txtKode.setBounds(125, 50, 220, 28);

        lblNama.setForeground(new java.awt.Color(62, 39, 35));
        lblNama.setText("Nama Menu");
        pnlForm.add(lblNama);
        lblNama.setBounds(15, 90, 105, 28);
        pnlForm.add(txtNama);
        txtNama.setBounds(125, 90, 220, 28);

        lblKategori.setForeground(new java.awt.Color(62, 39, 35));
        lblKategori.setText("Kategori");
        pnlForm.add(lblKategori);
        lblKategori.setBounds(15, 130, 105, 28);

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Pilih Kategori --", "Makanan", "Minuman", "Snack", "Dessert" }));
        pnlForm.add(cmbKategori);
        cmbKategori.setBounds(125, 130, 220, 28);

        lblSajian.setForeground(new java.awt.Color(62, 39, 35));
        lblSajian.setText("Sajian");
        pnlForm.add(lblSajian);
        lblSajian.setBounds(15, 170, 105, 28);

        rdoPanas.setBackground(new java.awt.Color(250, 243, 233));
        grpSajian.add(rdoPanas);
        rdoPanas.setText("Panas");
        pnlForm.add(rdoPanas);
        rdoPanas.setBounds(125, 170, 80, 28);

        rdoDingin.setBackground(new java.awt.Color(250, 243, 233));
        grpSajian.add(rdoDingin);
        rdoDingin.setText("Dingin");
        pnlForm.add(rdoDingin);
        rdoDingin.setBounds(210, 170, 90, 28);

        lblHarga.setForeground(new java.awt.Color(62, 39, 35));
        lblHarga.setText("Harga (Rp)");
        pnlForm.add(lblHarga);
        lblHarga.setBounds(15, 210, 105, 28);
        pnlForm.add(txtHarga);
        txtHarga.setBounds(125, 210, 220, 28);

        lblStok.setForeground(new java.awt.Color(62, 39, 35));
        lblStok.setText("Stok");
        pnlForm.add(lblStok);
        lblStok.setBounds(15, 250, 105, 28);
        pnlForm.add(txtStok);
        txtStok.setBounds(125, 250, 220, 28);

        lblTanggal.setForeground(new java.awt.Color(62, 39, 35));
        lblTanggal.setText("Tgl Input");
        pnlForm.add(lblTanggal);
        lblTanggal.setBounds(15, 290, 105, 28);

        dcTanggal.setDateFormatString("yyyy-MM-dd");
        pnlForm.add(dcTanggal);
        dcTanggal.setBounds(125, 290, 220, 28);

        lblStatus.setForeground(new java.awt.Color(62, 39, 35));
        lblStatus.setText("Status");
        pnlForm.add(lblStatus);
        lblStatus.setBounds(15, 330, 105, 28);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tersedia", "Habis", "Musiman" }));
        pnlForm.add(cmbStatus);
        cmbStatus.setBounds(125, 330, 220, 28);

        lblDeskripsi.setForeground(new java.awt.Color(62, 39, 35));
        lblDeskripsi.setText("Deskripsi");
        pnlForm.add(lblDeskripsi);
        lblDeskripsi.setBounds(15, 370, 105, 28);

        taDeskripsi.setColumns(20);
        taDeskripsi.setLineWrap(true);
        taDeskripsi.setRows(5);
        taDeskripsi.setWrapStyleWord(true);
        spDeskripsi.setViewportView(taDeskripsi);

        pnlForm.add(spDeskripsi);
        spDeskripsi.setBounds(125, 370, 220, 80);

        btnSimpan.setBackground(new java.awt.Color(46, 125, 50));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan");
        btnSimpan.setFocusPainted(false);
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        pnlForm.add(btnSimpan);
        btnSimpan.setBounds(15, 465, 78, 36);

        btnUbah.setBackground(new java.awt.Color(21, 101, 192));
        btnUbah.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUbah.setForeground(new java.awt.Color(255, 255, 255));
        btnUbah.setText("Ubah");
        btnUbah.setFocusPainted(false);
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });
        pnlForm.add(btnUbah);
        btnUbah.setBounds(102, 465, 78, 36);

        btnHapus.setBackground(new java.awt.Color(198, 40, 40));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.setFocusPainted(false);
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });
        pnlForm.add(btnHapus);
        btnHapus.setBounds(189, 465, 78, 36);

        btnReset.setBackground(new java.awt.Color(96, 125, 139));
        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReset.setForeground(new java.awt.Color(255, 255, 255));
        btnReset.setText("Reset");
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        pnlForm.add(btnReset);
        btnReset.setBounds(276, 465, 78, 36);

        getContentPane().add(pnlForm);
        pnlForm.setBounds(15, 75, 360, 515);

        pnlTabel.setBackground(new java.awt.Color(250, 243, 233));
        pnlTabel.setLayout(null);

        lblCari.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCari.setForeground(new java.awt.Color(62, 39, 35));
        lblCari.setText("Cari Data:");
        pnlTabel.add(lblCari);
        lblCari.setBounds(15, 15, 75, 30);

        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });
        pnlTabel.add(txtCari);
        txtCari.setBounds(92, 15, 280, 30);

        btnCetak.setBackground(new java.awt.Color(106, 27, 154));
        btnCetak.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("Cetak Laporan");
        btnCetak.setFocusPainted(false);
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });
        pnlTabel.add(btnCetak);
        btnCetak.setBounds(385, 14, 150, 32);

        btnKeluar.setBackground(new java.awt.Color(111, 78, 55));
        btnKeluar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnKeluar.setForeground(new java.awt.Color(255, 255, 255));
        btnKeluar.setText("Logout");
        btnKeluar.setFocusPainted(false);
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });
        pnlTabel.add(btnKeluar);
        btnKeluar.setBounds(545, 14, 115, 32);

        tblMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMenuMouseClicked(evt);
            }
        });
        spTabel.setViewportView(tblMenu);

        pnlTabel.add(spTabel);
        spTabel.setBounds(15, 60, 645, 440);

        getContentPane().add(pnlTabel);
        pnlTabel.setBounds(390, 75, 675, 515);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (!validasiInput()) {
            return;
        }
        int p = JOptionPane.showConfirmDialog(this, "Simpan data menu ini?",
                "Konfirmasi Simpan", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (p != JOptionPane.YES_OPTION) {
            return;
        }
        String sql = "INSERT INTO tb_menu (kode_menu, nama_menu, kategori, sajian, harga, stok, tgl_input, status, deskripsi) "
                + "VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, txtKode.getText().trim());
            ps.setString(2, txtNama.getText().trim());
            ps.setString(3, cmbKategori.getSelectedItem().toString());
            ps.setString(4, getSajian());
            ps.setInt(5, Integer.parseInt(txtHarga.getText().trim()));
            ps.setInt(6, Integer.parseInt(txtStok.getText().trim()));
            ps.setDate(7, new java.sql.Date(dcTanggal.getDate().getTime()));
            ps.setString(8, cmbStatus.getSelectedItem().toString());
            ps.setString(9, taDeskripsi.getText().trim());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } catch (SQLIntegrityConstraintViolationException e) {
            peringatan("Kode menu sudah terdaftar! Gunakan kode lain.", txtKode);
        } catch (SQLException e) {
            tampilError(e);
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (txtKode.isEditable()) {
            peringatan("Pilih data yang akan diubah dari tabel terlebih dahulu!", tblMenu);
            return;
        }
        if (!validasiInput()) {
            return;
        }
        int p = JOptionPane.showConfirmDialog(this, "Ubah data menu \"" + txtKode.getText() + "\"?",
                "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (p != JOptionPane.YES_OPTION) {
            return;
        }
        String sql = "UPDATE tb_menu SET nama_menu=?, kategori=?, sajian=?, harga=?, stok=?, tgl_input=?, status=?, deskripsi=? "
                + "WHERE kode_menu=?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, txtNama.getText().trim());
            ps.setString(2, cmbKategori.getSelectedItem().toString());
            ps.setString(3, getSajian());
            ps.setInt(4, Integer.parseInt(txtHarga.getText().trim()));
            ps.setInt(5, Integer.parseInt(txtStok.getText().trim()));
            ps.setDate(6, new java.sql.Date(dcTanggal.getDate().getTime()));
            ps.setString(7, cmbStatus.getSelectedItem().toString());
            ps.setString(8, taDeskripsi.getText().trim());
            ps.setString(9, txtKode.getText().trim());
            int hasil = ps.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil diubah!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan.", "Gagal", JOptionPane.WARNING_MESSAGE);
            }
            resetForm();
        } catch (SQLException e) {
            tampilError(e);
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (txtKode.isEditable()) {
            peringatan("Pilih data yang akan dihapus dari tabel terlebih dahulu!", tblMenu);
            return;
        }
        int p = JOptionPane.showConfirmDialog(this,
                "Yakin hapus menu \"" + txtNama.getText() + "\"?\nData yang dihapus tidak bisa dikembalikan.",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (p != JOptionPane.YES_OPTION) {
            return;
        }
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM tb_menu WHERE kode_menu = ?")) {
            ps.setString(1, txtKode.getText().trim());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } catch (SQLException e) {
            tampilError(e);
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyReleased
        // AUTO SEARCHING: tabel langsung terfilter setiap tombol dilepas
        tampilData(txtCari.getText().trim());
    }//GEN-LAST:event_txtCariKeyReleased

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        // CETAK LAPORAN dengan JasperReports (template: /laporan/laporan_menu.jrxml)
        try {
            DefaultJasperReportsContext.getInstance().setProperty("net.sf.jasperreports.awt.ignore.missing.font", "true");
            InputStream is = getClass().getResourceAsStream("/laporan/laporan_menu.jrxml");
            if (is == null) {
                JOptionPane.showMessageDialog(this, "File template laporan_menu.jrxml tidak ditemukan!",
                        "Error Laporan", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JasperReport laporan = JasperCompileManager.compileReport(is);
            Map<String, Object> param = new HashMap<>();
            param.put("P_CARI", "%" + txtCari.getText().trim() + "%");   // laporan ikut filter pencarian
            try (Connection c = Koneksi.getConnection()) {
                JasperPrint cetak = JasperFillManager.fillReport(laporan, param, c);
                if (cetak.getPages().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Tidak ada data untuk dicetak.",
                            "Informasi", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JasperViewer.viewReport(cetak, false);
                }
            }
        } catch (JRException e) {
            JOptionPane.showMessageDialog(this, "Gagal membuat laporan:\n" + e.getMessage(),
                    "Error Laporan", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            tampilError(e);
        }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        int p = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?",
                "Konfirmasi Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (p == JOptionPane.YES_OPTION) {
            new FormLogin().setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void tblMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMenuMouseClicked
        int b = tblMenu.getSelectedRow();
        if (b < 0) {
            return;
        }
        txtKode.setText(nilai(b, 0));
        txtKode.setEditable(false);                 // kode = primary key, tidak boleh diubah
        txtNama.setText(nilai(b, 1));
        cmbKategori.setSelectedItem(nilai(b, 2));
        if (nilai(b, 3).equals("Panas")) {
            rdoPanas.setSelected(true);
        } else {
            rdoDingin.setSelected(true);
        }
        txtHarga.setText(nilai(b, 4));
        txtStok.setText(nilai(b, 5));
        try {
            dcTanggal.setDate(fmtTanggal.parse(nilai(b, 6)));
        } catch (java.text.ParseException e) {
            dcTanggal.setDate(null);
        }
        cmbStatus.setSelectedItem(nilai(b, 7));
        taDeskripsi.setText(nilai(b, 8));
    }//GEN-LAST:event_tblMenuMouseClicked

    // ===================== METHOD BANTU =====================

    /** Menyiapkan model & lebar kolom JTable. */
    private void siapkanTabel() {
        model = new DefaultTableModel(new Object[]{"Kode", "Nama Menu", "Kategori", "Sajian", "Harga",
            "Stok", "Tgl Input", "Status", "Deskripsi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblMenu.setModel(model);
        tblMenu.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblMenu.setRowHeight(24);
        int[] lebar = {60, 140, 80, 60, 70, 45, 85, 70, 220};
        for (int i = 0; i < lebar.length; i++) {
            tblMenu.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
    }

    /** Mengisi JTable dari database; kata kunci kosong = tampilkan semua. */
    private void tampilData(String kunci) {
        model.setRowCount(0);
        String sql = "SELECT * FROM tb_menu WHERE kode_menu LIKE ? OR nama_menu LIKE ? OR kategori LIKE ? "
                + "OR sajian LIKE ? OR status LIKE ? ORDER BY kode_menu";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 1; i <= 5; i++) {
                ps.setString(i, "%" + kunci + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("kode_menu"), rs.getString("nama_menu"), rs.getString("kategori"),
                        rs.getString("sajian"), rs.getInt("harga"), rs.getInt("stok"),
                        rs.getString("tgl_input"), rs.getString("status"), rs.getString("deskripsi")});
                }
            }
        } catch (SQLException e) {
            tampilError(e);
        }
    }

    /** Validasi input kosong & format angka. */
    private boolean validasiInput() {
        if (txtKode.getText().trim().isEmpty()) {
            return peringatan("Kode menu tidak boleh kosong!", txtKode);
        }
        if (txtNama.getText().trim().isEmpty()) {
            return peringatan("Nama menu tidak boleh kosong!", txtNama);
        }
        if (cmbKategori.getSelectedIndex() == 0) {
            return peringatan("Silakan pilih kategori menu!", cmbKategori);
        }
        if (!rdoPanas.isSelected() && !rdoDingin.isSelected()) {
            return peringatan("Silakan pilih jenis sajian (Panas / Dingin)!", rdoPanas);
        }
        if (txtHarga.getText().trim().isEmpty()) {
            return peringatan("Harga tidak boleh kosong!", txtHarga);
        }
        if (txtStok.getText().trim().isEmpty()) {
            return peringatan("Stok tidak boleh kosong!", txtStok);
        }
        try {
            int harga = Integer.parseInt(txtHarga.getText().trim());
            int stok = Integer.parseInt(txtStok.getText().trim());
            if (harga < 0 || stok < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            return peringatan("Harga dan Stok harus berupa angka bulat positif!", txtHarga);
        }
        if (dcTanggal.getDate() == null) {
            return peringatan("Tanggal input tidak boleh kosong!", dcTanggal);
        }
        if (taDeskripsi.getText().trim().isEmpty()) {
            return peringatan("Deskripsi tidak boleh kosong!", taDeskripsi);
        }
        return true;
    }

    /** Menampilkan peringatan, fokus ke komponen, mengembalikan false. */
    private boolean peringatan(String pesan, java.awt.Component fokus) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
        fokus.requestFocus();
        return false;
    }

    private void tampilError(SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Terjadi kesalahan koneksi / database!\n\n" + e.getMessage(),
                "Error Koneksi", JOptionPane.ERROR_MESSAGE);
    }

    private String getSajian() {
        return rdoPanas.isSelected() ? "Panas" : "Dingin";
    }

    private String nilai(int baris, int kolom) {
        Object o = model.getValueAt(baris, kolom);
        return o == null ? "" : o.toString();
    }

    /** Mengosongkan form & memuat ulang tabel. */
    private void resetForm() {
        txtKode.setText("");
        txtKode.setEditable(true);
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        grpSajian.clearSelection();
        txtHarga.setText("");
        txtStok.setText("");
        dcTanggal.setDate(null);
        cmbStatus.setSelectedIndex(0);
        taDeskripsi.setText("");
        txtCari.setText("");
        tblMenu.clearSelection();
        tampilData("");
        txtKode.requestFocus();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JComboBox<String> cmbStatus;
    private com.toedter.calendar.JDateChooser dcTanggal;
    private javax.swing.ButtonGroup grpSajian;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblKode;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblSajian;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblStok;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlTabel;
    private javax.swing.JRadioButton rdoDingin;
    private javax.swing.JRadioButton rdoPanas;
    private javax.swing.JScrollPane spDeskripsi;
    private javax.swing.JScrollPane spTabel;
    private javax.swing.JTextArea taDeskripsi;
    private javax.swing.JTable tblMenu;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}

