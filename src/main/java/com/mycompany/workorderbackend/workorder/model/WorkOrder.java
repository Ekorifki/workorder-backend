package com.mycompany.workorderbackend.workorder.model;

import jakarta.persistence.*;

@Entity
@Table(name = "work_order")
public class WorkOrder {

    @Id
    @Column(name = "id_work_order")
    private String idWorkOrder;

    @Column(name = "tanggal_wo")
    private String tanggalWo;

    @Column(name = "nama_pelanggan")
    private String namaPelanggan;

    @Column(name = "nomor_telepon")
    private String nomorTelepon;

    @Column(name = "alamat")
    private String alamat;

    @Column(name = "id_barang")
    private String idBarang;

    @Column(name = "nama_barang")
    private String namaBarang;

    @Column(name = "spesifikasi")
    private String spesifikasi;

    public WorkOrder() {}

    public String getIdWorkOrder() { return idWorkOrder; }
    public void setIdWorkOrder(String idWorkOrder) { this.idWorkOrder = idWorkOrder; }

    public String getTanggalWo() { return tanggalWo; }
    public void setTanggalWo(String tanggalWo) { this.tanggalWo = tanggalWo; }

    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }

    public String getNomorTelepon() { return nomorTelepon; }
    public void setNomorTelepon(String nomorTelepon) { this.nomorTelepon = nomorTelepon; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getIdBarang() { return idBarang; }
    public void setIdBarang(String idBarang) { this.idBarang = idBarang; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }

    public String getSpesifikasi() { return spesifikasi; }
    public void setSpesifikasi(String spesifikasi) { this.spesifikasi = spesifikasi; }
}
