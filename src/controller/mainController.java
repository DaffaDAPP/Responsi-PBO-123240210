/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.koneksiDB;
import View.Kredit.ViewData;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;
import model.developer;

/**
 *
 * @author Lab Informatika
 */
public class mainController {
    ViewData view;
    koneksiDB db;
    
    public mainController(ViewData view, koneksiDB db){
        this.view = view;
        this.db = db;
        loadData();
        
        view.btnAdd.addActionListener(new ActionListener(){
                @Override
        public Void actionPerformed(ActionEvent e){
        try{
            String nama = view.tfNama.getText();
            String tipe = view.cbTipe.getSelectedItem().toString();
            
            int jaminan = Integer.parseInt(view.tfJaminan.getText());
            int kapasitas = Integer.parseInt(view.tfKapasitas.getText());
            int karakter = Integer.parseInt(view.tfKarakter.getText());
            
            developer dev = new developer(nama, tipe, jaminan, kapasitas, karakter);
            double score = dev.hitungNilaiAkhir();
            String status = dev.tentukanStatus(score);
            
            String query = "INSERT INTO recruit (nama, tipe, jaminan, kapasitas, karakter, score, status)" +
                    "VALUES ('"+nama+", "+tipe+", "+jaminan+", "+kapasitas+", "+karakter+", "+score+", "+status+"')";
            db.getConnection().createStatement().executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Data Berhasil Ditambahkan!");
            
            loadData();
            
        }
        catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, "Input Nilai Harus Berupa ANgka Bulat");
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(null, "Error DB");
        }
       }           
        
}
    
}
}
