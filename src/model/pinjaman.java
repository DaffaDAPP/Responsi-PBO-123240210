/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class pinjaman {
    private String nama;
    private String tipe;
    int jaminan, kapasitas, karakter;

    public pinjaman(String nama, String tipe, int jaminan, int kapasitas, int karakter) {
        this.nama = nama;
        this.tipe = tipe;
        this.jaminan = jaminan;
        this.kapasitas = kapasitas;
        this.karakter = karakter;
    }
    
    public String getNama(){ return nama; }
    public String getTipe(){ return tipe; }
    public int getJaminan(){ return jaminan;}
    public int getKapasitas(){ return kapasitas;}
    public int getKarakter(){ return karakter;}
}
