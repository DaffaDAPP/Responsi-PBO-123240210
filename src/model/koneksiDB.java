/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Lab Informatika
 */
public class koneksiDB {
    static final String DB_URL = "jdbc:mysql://localhost/recruit_db";
    static final String USER = "root";
    static final String PASS = "";
    Connection conn;
    Statement stmt;
    public koneksiDB(){
        try {
            class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            stmt = conn.createStatement();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "koneksi gagal: " + e.getMessage());
        }
    }
    public Connection getConnection(){ return conn;}
}
