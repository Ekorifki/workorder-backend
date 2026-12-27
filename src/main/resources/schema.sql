CREATE DATABASE IF NOT EXISTS db_alexander;
USE db_alexander;

CREATE TABLE IF NOT EXISTS work_order (
    id_work_order VARCHAR(50) PRIMARY KEY,
    tanggal_wo VARCHAR(20),
    nama_pelanggan VARCHAR(100),
    nomor_telepon VARCHAR(30),
    alamat TEXT,
    id_barang VARCHAR(50),
    nama_barang VARCHAR(100),
    spesifikasi TEXT
);
