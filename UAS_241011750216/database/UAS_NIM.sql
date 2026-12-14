-- =====================================================
-- UAS Java II - Tema 6 : Menu Makanan & Minuman Kafe
-- GANTI "UAS_NIM" dengan UAS_<NIM kamu> (contoh UAS_23423426)
-- =====================================================
CREATE DATABASE IF NOT EXISTS UAS_NIM;
USE UAS_NIM;

CREATE TABLE IF NOT EXISTS tb_login (
    username VARCHAR(30) PRIMARY KEY,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS tb_menu (
    kode_menu  VARCHAR(10)  PRIMARY KEY,   -- JTextField
    nama_menu  VARCHAR(100) NOT NULL,      -- JTextField
    kategori   VARCHAR(30)  NOT NULL,      -- JComboBox
    sajian     VARCHAR(10)  NOT NULL,      -- JRadioButton (Panas/Dingin)
    harga      INT          NOT NULL,      -- JTextField
    stok       INT          NOT NULL,      -- JTextField
    tgl_input  DATE         NOT NULL,      -- JDateChooser
    status     VARCHAR(20)  NOT NULL,      -- JComboBox
    deskripsi  TEXT                        -- JTextArea
);

INSERT IGNORE INTO tb_login VALUES ('admin', 'admin123');

INSERT IGNORE INTO tb_menu VALUES
('MN001', 'Nasi Goreng Spesial', 'Makanan', 'Panas',  25000, 30, '2026-12-01', 'Tersedia', 'Nasi goreng dengan telur, ayam, dan kerupuk'),
('MN002', 'Kopi Susu Gula Aren', 'Minuman', 'Dingin', 22000, 50, '2026-12-01', 'Tersedia', 'Espresso, susu segar, dan gula aren'),
('MN003', 'Cappuccino',          'Minuman', 'Panas',  24000, 40, '2026-12-02', 'Tersedia', 'Kopi dengan foam susu tebal'),
('MN004', 'Kentang Goreng',      'Snack',   'Panas',  18000, 25, '2026-12-02', 'Tersedia', 'Kentang goreng renyah dengan saus sambal'),
('MN005', 'Es Teh Lemon',        'Minuman', 'Dingin', 12000, 0,  '2026-12-03', 'Habis',    'Teh dingin segar dengan perasan lemon'),
('MN006', 'Choco Lava Cake',     'Dessert', 'Panas',  28000, 15, '2026-12-05', 'Musiman',  'Kue cokelat dengan lelehan cokelat hangat');
