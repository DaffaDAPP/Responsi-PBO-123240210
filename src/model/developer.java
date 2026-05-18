/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class developer extends pinjaman implements interfaceEvaluasi{
    public developer(String nama, String tipe, int jaminan, int kapasitas, int karakter){
        super(nama, tipe, jaminan, kapasitas, karakter);
    }
    
    @Override
    public double hitungNilaiAkhir(){
        if (getTipe().equals("Pinjaman Personal")) {
            return (getJaminan()*0.3 + getKapasitas()*0.3 + getKarakter()*0.4);
        }
        if (getTipe().equals("Pinjaman Usaha")) {
            return (getJaminan()*0.4 + getKapasitas()*0.4 + getKarakter()*0.2);
        }
        return 0;
    }
    
    @Override
    public String tentukanStatus(double nilaiAkhir){
        return(nilaiAkhir >= 80)?"DISETUJUI" : "DITOLAK";
    }
}
