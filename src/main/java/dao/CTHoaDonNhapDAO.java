// File: src/main/java/dao/CTHoaDonNhapDAO.java (TẠO MỚI)
package dao;

import model.CTHoaDonNhap;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CTHoaDonNhapDAO {

    /**
     * Lấy chi tiết Hóa đơn nhập (bao gồm tên truyện) theo ID Hóa đơn.
     */
    public List<CTHoaDonNhap> getCTHoaDonNhapByHoaDonId(int idHoaDonNhap) {
        List<CTHoaDonNhap> listCT = new ArrayList<>();
        // Cần JOIN với tblTruyen để lấy tên truyện hiển thị
        String SQL =
                "SELECT ct.*, t.tenTruyen FROM tblChiTietHoaDonNhap ct " +
                        "JOIN tblTruyen t ON ct.idTruyen = t.id " +
                        "WHERE ct.idHoaDonNhap = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL)) {

            ps.setInt(1, idHoaDonNhap);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CTHoaDonNhap ct = new CTHoaDonNhap();

                    // Giả định bạn có Setters cho các trường trong CTHoaDonNhap
                    ct.setId(rs.getInt("id"));
                    ct.setIdHoaDonNhap(rs.getInt("idHoaDonNhap"));
                    ct.setIdTruyen(rs.getInt("idTruyen"));
                    ct.setSoLuongNhap(rs.getInt("soLuongNhap"));
                    ct.setGiaNhap(rs.getDouble("giaNhap"));
                    ct.setThanhTien(rs.getDouble("thanhTien"));

                    // Cần có setter/trường setTenTruyen trong Model CTHoaDonNhap
                    ct.setTenTruyen(rs.getString("tenTruyen"));

                    listCT.add(ct);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listCT;
    }
}