package model;

import java.sql.Timestamp; // Đã sửa từ LocalDateTime

public class HoaDonNhap {
    private int id;
    private String maHDN;
    private Timestamp ngayNhap; // Đã sửa kiểu dữ liệu
    private int idNhaCungCap;
    private int idNhanVien;
    private double tongTien;
    private boolean trangThaiThanhToan;

    public HoaDonNhap() {}

    // Constructor cho Thêm mới (Giữ nguyên)
    public HoaDonNhap(String maHDN, int idNhaCungCap, int idNhanVien, double tongTien, boolean trangThaiThanhToan) {
        this.maHDN = maHDN;
        this.idNhaCungCap = idNhaCungCap;
        this.idNhanVien = idNhanVien;
        this.tongTien = tongTien;
        this.trangThaiThanhToan = trangThaiThanhToan;
    }

    // --- CONSTRUCTOR MỚI: Dùng để ánh xạ dữ liệu từ DAO (Đã sửa kiểu Timestamp) ---
    public HoaDonNhap(int id, String maHDN, Timestamp ngayNhap, int idNhaCungCap, int idNhanVien, double tongTien, boolean trangThaiThanhToan) {
        this.id = id;
        this.maHDN = maHDN;
        this.ngayNhap = ngayNhap; // Đã sửa kiểu dữ liệu
        this.idNhaCungCap = idNhaCungCap;
        this.idNhanVien = idNhanVien;
        this.tongTien = tongTien;
        this.trangThaiThanhToan = trangThaiThanhToan;
    }


    // Getters (Đã sửa kiểu dữ liệu)
    public int getId() { return id; }
    public String getMaHDN() { return maHDN; }
    public Timestamp getNgayNhap() { return ngayNhap; } // Đã sửa
    public int getIdNhaCungCap() { return idNhaCungCap; }
    public int getIdNhanVien() { return idNhanVien; }
    public double getTongTien() { return tongTien; }
    public boolean isTrangThaiThanhToan() { return trangThaiThanhToan; }

    // Setters (Đã sửa kiểu dữ liệu)
    public void setId(int id) { this.id = id; }
    public void setMaHDN(String maHDN) { this.maHDN = maHDN; }
    public void setNgayNhap(Timestamp ngayNhap) { this.ngayNhap = ngayNhap; } // Đã sửa
    public void setIdNhaCungCap(int idNhaCungCap) { this.idNhaCungCap = idNhaCungCap; }
    public void setIdNhanVien(int idNhanVien) { this.idNhanVien = idNhanVien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public void setTrangThaiThanhToan(boolean trangThaiThanhToan) { this.trangThaiThanhToan = trangThaiThanhToan; }
}