package model;

public class CTHoaDonNhap {
    private int id; // ID của chi tiết, nếu có
    private int idHoaDonNhap;
    private int idTruyen;
    private int soLuongNhap;
    private double giaNhap;
    private double thanhTien;

    // THÊM: Trường để lưu tên truyện khi đọc dữ liệu JOIN từ DB
    private String tenTruyen;

    public CTHoaDonNhap() {}

    // Constructor cho Thêm mới (Giữ nguyên)
    public CTHoaDonNhap(int idHoaDonNhap, int idTruyen, int soLuongNhap, double giaNhap) {
        this.idHoaDonNhap = idHoaDonNhap;
        this.idTruyen = idTruyen;
        this.soLuongNhap = soLuongNhap;
        this.giaNhap = giaNhap;
        this.thanhTien = soLuongNhap * giaNhap;
    }

    // Getters (Giữ nguyên)
    public int getId() { return id; }
    public int getIdHoaDonNhap() { return idHoaDonNhap; }
    public int getIdTruyen() { return idTruyen; }
    public int getSoLuongNhap() { return soLuongNhap; }
    public double getGiaNhap() { return giaNhap; }
    public double getThanhTien() { return thanhTien; }

    // Setters (Giữ nguyên)
    public void setId(int id) { this.id = id; }
    public void setIdHoaDonNhap(int idHoaDonNhap) { this.idHoaDonNhap = idHoaDonNhap; }
    public void setIdTruyen(int idTruyen) { this.idTruyen = idTruyen; }
    public void setSoLuongNhap(int soLuongNhap) { this.soLuongNhap = soLuongNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }
    public void setThanhTien(double thanhTien) { this.thanhTien = thanhTien; }

    // --- Getter và Setter MỚI cho tenTruyen ---
    /**
     * Lấy tên truyện (chỉ được gán khi truy vấn Chi tiết Hóa đơn)
     */
    public String getTenTruyen() {
        return tenTruyen;
    }

    /**
     * Thiết lập tên truyện từ kết quả JOIN trong CTHoaDonNhapDAO
     */
    public void setTenTruyen(String tenTruyen) {
        this.tenTruyen = tenTruyen;
    }
}