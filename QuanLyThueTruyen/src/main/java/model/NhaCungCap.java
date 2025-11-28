package model;

public class NhaCungCap {
    private int id;
    private String maNCC;
    private String tenNCC;
    private String diaChi;
    private String sdt;
    private String email;
    private boolean trangThai;

    // THÊM: Trường để lưu kết quả thống kê chi phí nhập hàng
    private double tongChiPhi;

    // Constructors
    public NhaCungCap() {}

    // Cần thêm Constructor đầy đủ tham số để dùng trong DAO
    public NhaCungCap(int id, String maNCC, String tenNCC, String diaChi, String sdt, String email, boolean trangThai) {
        this.id = id;
        this.maNCC = maNCC;
        this.tenNCC = tenNCC;
        this.diaChi = diaChi;
        this.sdt = sdt;
        this.email = email;
        this.trangThai = trangThai;
    }

    public NhaCungCap(String maNCC, String tenNCC, String diaChi, String sdt, String email, boolean trangThai) {
        this.maNCC = maNCC;
        this.tenNCC = tenNCC;
        this.diaChi = diaChi;
        this.sdt = sdt;
        this.email = email;
        this.trangThai = trangThai;
    }


    // --- Getter và Setter Cũ (Giữ nguyên) ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMaNCC() { return maNCC; }
    public void setMaNCC(String maNCC) { this.maNCC = maNCC; }
    public String getTenNCC() { return tenNCC; }
    public void setTenNCC(String tenNCC) { this.tenNCC = tenNCC; }
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isTrangThai() { return trangThai; }
    public void setTrangThai(boolean trangThai) { this.trangThai = trangThai; }


    // --- Getter và Setter MỚI cho Thống kê ---
    /**
     * Lấy tổng chi phí nhập hàng (dùng cho mục đích Thống kê/Báo cáo).
     */
    public double getTongChiPhi() {
        return tongChiPhi;
    }

    /**
     * Thiết lập tổng chi phí nhập hàng (dùng để lưu kết quả từ truy vấn DAO).
     */
    public void setTongChiPhi(double tongChiPhi) {
        this.tongChiPhi = tongChiPhi;
    }
}