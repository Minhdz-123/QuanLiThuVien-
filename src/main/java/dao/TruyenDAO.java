package dao;

import model.Truyen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TruyenDAO {

    private static final String SELECT_ALL_TRUYEN = "SELECT * FROM tblTruyen";
    private static final String SELECT_TRUYEN_BY_MA = "SELECT * FROM tblTruyen WHERE maTruyen = ?";
    private static final String INSERT_TRUYEN =
            "INSERT INTO tblTruyen (maTruyen, tenTruyen, tacGia, theLoai, giaThue) VALUES (?, ?, ?, ?, ?)";

    // 1. Lấy danh sách tất cả truyện (để hiển thị trong giao diện nhập)
    public List<Truyen> selectAllTruyen() {
        List<Truyen> listTruyen = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_TRUYEN);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Truyen truyen = new Truyen();
                truyen.setId(rs.getInt("id"));
                truyen.setMaTruyen(rs.getString("maTruyen"));
                truyen.setTenTruyen(rs.getString("tenTruyen"));
                truyen.setTacGia(rs.getString("tacGia"));
                truyen.setTheLoai(rs.getString("theLoai"));
                truyen.setGiaThue(rs.getDouble("giaThue"));
                listTruyen.add(truyen);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listTruyen;
    }

    // 2. Tìm Truyện bằng Mã (dùng khi thêm chi tiết hóa đơn nhập)
    public Truyen selectTruyenByMa(String maTruyen) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_TRUYEN_BY_MA)) {

            ps.setString(1, maTruyen);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Truyen truyen = new Truyen();
                    truyen.setId(rs.getInt("id"));
                    truyen.setMaTruyen(rs.getString("maTruyen"));
                    truyen.setTenTruyen(rs.getString("tenTruyen"));
                    truyen.setTacGia(rs.getString("tacGia"));
                    truyen.setTheLoai(rs.getString("theLoai"));
                    truyen.setGiaThue(rs.getDouble("giaThue"));
                    return truyen;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // 3. Thêm truyện mới (nếu mã truyện chưa tồn tại trong hệ thống)
    public boolean insertTruyen(Truyen truyen) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_TRUYEN)) {

            ps.setString(1, truyen.getMaTruyen());
            ps.setString(2, truyen.getTenTruyen());
            ps.setString(3, truyen.getTacGia());
            ps.setString(4, truyen.getTheLoai());
            ps.setDouble(5, truyen.getGiaThue());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}