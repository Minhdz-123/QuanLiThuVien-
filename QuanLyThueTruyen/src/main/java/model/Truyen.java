package model;

import java.time.LocalDateTime;

public class Truyen {
    private int id;
    private String maTruyen;
    private String tenTruyen;
    private String tacGia;
    private String theLoai;
    private double giaThue;

    public Truyen() {}

    // Constructor cho Thêm mới
    public Truyen(String maTruyen, String tenTruyen, String tacGia, String theLoai, double giaThue) {
        this.maTruyen = maTruyen;
        this.tenTruyen = tenTruyen;
        this.tacGia = tacGia;
        this.theLoai = theLoai;
        this.giaThue = giaThue;
    }

    // Getters
    public int getId() { return id; }
    public String getMaTruyen() { return maTruyen; }
    public String getTenTruyen() { return tenTruyen; }
    public String getTacGia() { return tacGia; }
    public String getTheLoai() { return theLoai; }
    public double getGiaThue() { return giaThue; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setMaTruyen(String maTruyen) { this.maTruyen = maTruyen; }
    public void setTenTruyen(String tenTruyen) { this.tenTruyen = tenTruyen; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }
    public void setTheLoai(String theLoai) { this.theLoai = theLoai; }
    public void setGiaThue(double giaThue) { this.giaThue = giaThue; }
}