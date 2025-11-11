package com.example.project.model;

import java.time.LocalDate;

public class DataKesehatan {
    private String nama;
    private LocalDate tanggal;
    private double suhuTubuh;
    private String keterangan;

    public DataKesehatan(String nama, LocalDate tanggal, double suhuTubuh, String keterangan) {
        this.nama = nama;
        this.tanggal = tanggal;
        this.suhuTubuh = suhuTubuh;
        this.keterangan = keterangan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public double getSuhuTubuh() {
        return suhuTubuh;
    }

    public void setSuhuTubuh(double suhuTubuh) {
        this.suhuTubuh = suhuTubuh;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}