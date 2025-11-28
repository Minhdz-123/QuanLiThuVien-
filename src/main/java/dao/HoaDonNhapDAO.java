package dao;

import model.CTHoaDonNhap;
import model.HoaDonNhap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList; // Cần thiết
import java.util.List;
import java.sql.Timestamp;
import java.time.LocalDateTime; // Cần thiết để chuyển đổi

public class HoaDonNhapDAO {

    private static final String INSERT_HDN =
            "INSERT INTO tblHoaDonNhap (maHDN, idNhaCungCap, idNhanVien, tongTien, trangThaiThanhToan) VALUES (?, ?, ?, ?, ?)";
    private static final String INSERT_CTHDN =
            "INSERT INTO tblChiTietHoaDonNhap (idHoaDonNhap, idTruyen, soLuongNhap, giaNhap, thanhTien) VALUES (?, ?, ?, ?, ?)";

    // SQL để lấy thông tin Header của 1 Hóa đơn Nhập
    private static final String SELECT_HDN_BY_ID =
            "SELECT id, maHDN, idNhaCungCap, idNhanVien, ngayNhap, tongTien, trangThaiThanhToan " +
                    "FROM tblHoaDonNhap WHERE id = ?";

    // SQL để lấy lịch sử Hóa đơn Nhập của 1 NCC
    private static final String SELECT_HDN_BY_NCC_ID =
            "SELECT id, maHDN, idNhaCungCap, idNhanVien, ngayNhap, tongTien, trangThaiThanhToan " +
                    "FROM tblHoaDonNhap WHERE idNhaCungCap = ? ORDER BY ngayNhap DESC";

    /**
     * Hàm ánh xạ ResultSet sang đối tượng HoaDonNhap
     */
    // Trong file HoaDonNhapDAO.java
    /**
     * Hàm ánh xạ ResultSet sang đối tượng HoaDonNhap
     * (Đã sửa để chuyển đổi từ Timestamp sang LocalDateTime)
     */
    private HoaDonNhap mapResultSetToHoaDonNhap(ResultSet rs) throws SQLException {


        return new HoaDonNhap(
                rs.getInt("id"),
                rs.getString("maHDN"),
                rs.getTimestamp("ngayNhap") ,// SỬ DỤNG BIẾN ĐÃ CHUYỂN ĐỔI
                rs.getInt("idNhaCungCap"),
                rs.getInt("idNhanVien"),
                rs.getDouble("tongTien"),
                rs.getBoolean("trangThaiThanhToan")
        );
    }

    // ... (Hàm taoHoaDonNhap giữ nguyên) ...
    public boolean taoHoaDonNhap(HoaDonNhap hdn, List<CTHoaDonNhap> listCTHDN) {
        // ... (Logic Transaction) ...
        Connection conn = null;
        boolean success = false;
        // ... (Khối try-catch-finally hoàn chỉnh) ...
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Bắt đầu Transaction

            // --- BƯỚC 1: TẠO HÓA ĐƠN NHẬP (Lấy ID vừa tạo) ---
            PreparedStatement psHDN = conn.prepareStatement(INSERT_HDN, Statement.RETURN_GENERATED_KEYS);
            psHDN.setString(1, hdn.getMaHDN());
            // Giả định bạn có hàm getIdNhaCungCap(), getIdNhanVien(), etc.
            psHDN.setInt(2, hdn.getIdNhaCungCap());
            psHDN.setInt(3, hdn.getIdNhanVien());
            psHDN.setDouble(4, hdn.getTongTien());
            psHDN.setBoolean(5, hdn.isTrangThaiThanhToan());

            int rowsAffected = psHDN.executeUpdate();
            if (rowsAffected == 0) {
                conn.rollback();
                return false;
            }

            // Lấy ID tự tăng của Hóa Đơn Nhập vừa tạo
            int idHoaDonNhap = -1;
            ResultSet rs = psHDN.getGeneratedKeys();
            if (rs.next()) {
                idHoaDonNhap = rs.getInt(1);
            } else {
                conn.rollback();
                return false;
            }

            // --- BƯỚC 2: TẠO CHI TIẾT HÓA ĐƠN NHẬP ---
            PreparedStatement psCTHDN = conn.prepareStatement(INSERT_CTHDN);
            for (CTHoaDonNhap ct : listCTHDN) {
                psCTHDN.setInt(1, idHoaDonNhap); // Sử dụng ID vừa lấy
                psCTHDN.setInt(2, ct.getIdTruyen());
                psCTHDN.setInt(3, ct.getSoLuongNhap());
                psCTHDN.setDouble(4, ct.getGiaNhap());
                psCTHDN.setDouble(5, ct.getThanhTien());
                psCTHDN.addBatch(); // Thêm vào Batch để tăng tốc độ
            }

            // Thực thi Batch
            int[] updateCounts = psCTHDN.executeBatch();

            // Kiểm tra kết quả Batch (kiểm tra đơn giản)
            for (int count : updateCounts) {
                if (count <= 0) {
                    conn.rollback();
                    return false;
                }
            }

            conn.commit(); // Giao dịch thành công
            success = true;

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback(); // Nếu có lỗi, rollback
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            success = false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
        return success;
    }


    // ----------------------------------------------------------------------
    // PHƯƠNG THỨC MỚI 1: Lấy thông tin Header của 1 Hóa đơn Nhập (Cho /hdn-chitiet)
    // ----------------------------------------------------------------------

    /**
     * Lấy một Hóa Đơn Nhập duy nhất theo ID.
     */
    public HoaDonNhap getHoaDonNhapById(int idHDN) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_HDN_BY_ID)) {

            ps.setInt(1, idHDN);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToHoaDonNhap(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ----------------------------------------------------------------------
    // PHƯƠNG THỨC MỚI 2: Lấy lịch sử Hóa đơn Nhập theo ID NCC (Cho /ncc-chitiet)
    // ----------------------------------------------------------------------

    /**
     * Lấy danh sách tất cả Hóa Đơn Nhập theo ID của Nhà Cung Cấp.
     * Phương thức này được dùng để hiển thị lịch sử nhập hàng của một NCC cụ thể.
     *
     * @param idNCC ID của Nhà Cung Cấp
     * @return List<HoaDonNhap> danh sách Hóa Đơn Nhập liên quan.
     */
    public List<HoaDonNhap> getHoaDonNhapByNhaCungCapId(int idNCC) {
        List<HoaDonNhap> listHDN = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_HDN_BY_NCC_ID)) {

            ps.setInt(1, idNCC); // Thiết lập tham số là ID NCC

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listHDN.add(mapResultSetToHoaDonNhap(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listHDN;
    }
}