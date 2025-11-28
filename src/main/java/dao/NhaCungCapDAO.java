package dao;

import model.NhaCungCap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhaCungCapDAO {

    // Kịch bản : Lấy NCC theo ID (Cần cho chức năng Sửa)
    public NhaCungCap getNhaCungCapById(int id) {
        // LƯU Ý: Tên bảng là tblNhaCungCap
        String sql = "SELECT * FROM tblNhaCungCap WHERE id = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    NhaCungCap ncc = new NhaCungCap();
                    ncc.setId(rs.getInt("id"));
                    ncc.setMaNCC(rs.getString("maNCC"));
                    ncc.setTenNCC(rs.getString("tenNCC"));
                    ncc.setDiaChi(rs.getString("diaChi"));
                    ncc.setSdt(rs.getString("soDienThoai"));
                    ncc.setEmail(rs.getString("email"));
                    ncc.setTrangThai(rs.getBoolean("trangThai"));
                    return ncc;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Kịch bản : Lấy danh sách tất cả NCC
    public List<NhaCungCap> getDanhSachNCC() {
        List<NhaCungCap> dsNCC = new ArrayList<>();
        String sql = "SELECT * FROM tblNhaCungCap";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap();
                ncc.setId(rs.getInt("id"));
                ncc.setMaNCC(rs.getString("maNCC"));
                ncc.setTenNCC(rs.getString("tenNCC"));
                ncc.setDiaChi(rs.getString("diaChi"));
                ncc.setSdt(rs.getString("soDienThoai")); // Lưu ý: Tên cột DB là soDienThoai
                ncc.setEmail(rs.getString("email"));
                ncc.setTrangThai(rs.getBoolean("trangThai"));
                dsNCC.add(ncc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsNCC;
    }

    // Kịch bản (trang 40): Thêm NCC mới
    public boolean themNhaCungCap(NhaCungCap ncc) {
        String sql = "INSERT INTO tblNhaCungCap (maNCC, tenNCC, diaChi, soDienThoai, email, trangThai) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ncc.getMaNCC());
            ps.setString(2, ncc.getTenNCC());
            ps.setString(3, ncc.getDiaChi());
            ps.setString(4, ncc.getSdt()); // Lưu ý: Tên cột DB là soDienThoai
            ps.setString(5, ncc.getEmail());
            ps.setBoolean(6, ncc.isTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kịch bản: Cập nhật thông tin NCC (Sửa)
    public boolean capNhatNhaCungCap(NhaCungCap ncc) {
        String sql = "UPDATE tblNhaCungCap SET maNCC=?, tenNCC=?, diaChi=?, soDienThoai=?, email=?, trangThai=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ncc.getMaNCC());
            ps.setString(2, ncc.getTenNCC());
            ps.setString(3, ncc.getDiaChi());
            ps.setString(4, ncc.getSdt()); // Lưu ý: Tên cột DB là soDienThoai
            ps.setString(5, ncc.getEmail());
            ps.setBoolean(6, ncc.isTrangThai());
            ps.setInt(7, ncc.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kịch bản: Xóa NCC
    public boolean xoaNhaCungCap(int id) {
        String sql = "DELETE FROM tblNhaCungCap WHERE id = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<NhaCungCap> thongKeNCCTheoChiPhi() {
        List<NhaCungCap> listThongKe = new ArrayList<>();
        String SQL_THONG_KE = "SELECT n.id, n.tenNCC, n.maNCC, SUM(hdn.tongTien) AS tongChiPhi " +
                "FROM tblNhaCungCap n " +
                "JOIN tblHoaDonNhap hdn ON n.id = hdn.idNhaCungCap " +
                "GROUP BY n.id, n.tenNCC, n.maNCC " +
                "ORDER BY tongChiPhi DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_THONG_KE);
             ResultSet rs = ps.executeQuery()) { // <--- BẮT ĐẦU khối try-with-resources

            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap();

                // Gán giá trị bằng Setter
                ncc.setId(rs.getInt("id"));
                ncc.setMaNCC(rs.getString("maNCC"));
                ncc.setTenNCC(rs.getString("tenNCC"));

                // LẤY VÀ GÁN KẾT QUẢ THỐNG KÊ
                double tongChiPhi = rs.getDouble("tongChiPhi");
                ncc.setTongChiPhi(tongChiPhi);

                listThongKe.add(ncc);
            } // <--- KẾT THÚC khối while

        } catch (SQLException e) { // <--- KẾT THÚC khối try-with-resources VÀ BẮT ĐẦU khối catch
            e.printStackTrace();
        } // <--- KẾT THÚC khối catch

        return listThongKe;
    } // <--- KẾT THÚC phương thức
}
// Trong file NhaCungCapDAO.java

