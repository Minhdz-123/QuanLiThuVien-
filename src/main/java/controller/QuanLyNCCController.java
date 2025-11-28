package controller;

import dao.NhaCungCapDAO;
import model.NhaCungCap;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "QuanLyNCCController", urlPatterns = {"/quanly-ncc"})
public class QuanLyNCCController extends HttpServlet {

    private NhaCungCapDAO nccDAO;
    private static final String NCC_PAGE = "GDQuanLyNCC.jsp";

    @Override
    public void init() {
        nccDAO = new NhaCungCapDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            switch (action) {
                case "edit":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteNhaCungCap(request, response);
                    break;
                case "list":
                default:
                    listNhaCungCap(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "them":
                    insertNhaCungCap(request, response);
                    break;
                case "capnhat":
                    updateNhaCungCap(request, response);
                    break;
                case "list":
                default:
                    listNhaCungCap(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listNhaCungCap(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<NhaCungCap> dsNCC = nccDAO.getDanhSachNCC();
        request.setAttribute("dsNCC", dsNCC);
        RequestDispatcher dispatcher = request.getRequestDispatcher(NCC_PAGE);
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lấy ID NCC cần sửa và hiển thị form sửa
        int id = Integer.parseInt(request.getParameter("id"));
        NhaCungCap existingNCC = nccDAO.getNhaCungCapById(id);

        // Đặt NCC vào request, JSP sẽ sử dụng để điền vào form sửa
        request.setAttribute("nccEdit", existingNCC);
        listNhaCungCap(request, response); // Chuyển hướng về trang list để hiển thị form sửa
    }

    private void insertNhaCungCap(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy dữ liệu từ form (Tên tham số phải khớp với JSP)
        String maNCC = request.getParameter("inMaNCC");
        String tenNCC = request.getParameter("inTenNCC");
        String diaChi = request.getParameter("inDiaChi");
        String sdt = request.getParameter("inSoDienThoai"); // Tên tham số trong JSP
        String email = request.getParameter("email");
        boolean trangThai = true; // Mặc định là Hoạt động khi thêm mới

        NhaCungCap newNCC = new NhaCungCap(maNCC, tenNCC, diaChi, sdt, email, trangThai);
        boolean success = nccDAO.themNhaCungCap(newNCC);

        if (success) {
            request.setAttribute("message", "Thêm nhà cung cấp thành công!");
        } else {
            request.setAttribute("message", "Thêm nhà cung cấp thất bại. Có thể Mã NCC đã trùng.");
        }
        listNhaCungCap(request, response);
    }

    private void updateNhaCungCap(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy dữ liệu từ form (bao gồm cả ID ẩn)
        int id = Integer.parseInt(request.getParameter("id"));
        String maNCC = request.getParameter("inMaNCC");
        String tenNCC = request.getParameter("inTenNCC");
        String diaChi = request.getParameter("inDiaChi");
        String sdt = request.getParameter("inSoDienThoai");
        String email = request.getParameter("email");

        boolean trangThai = (request.getParameter("trangThai") != null);

        NhaCungCap ncc = new NhaCungCap(maNCC, tenNCC, diaChi, sdt, email, trangThai);
        ncc.setId(id);

        boolean success = nccDAO.capNhatNhaCungCap(ncc);

        if (success) {
            request.setAttribute("message", "Cập nhật nhà cung cấp thành công!");
        } else {
            request.setAttribute("message", "Cập nhật nhà cung cấp thất bại.");
        }
        listNhaCungCap(request, response);
    }

    private void deleteNhaCungCap(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = nccDAO.xoaNhaCungCap(id);

        if (success) {
            request.setAttribute("message", "Xóa nhà cung cấp thành công!");
        } else {
            request.setAttribute("message", "Xóa nhà cung cấp thất bại.");
        }
        listNhaCungCap(request, response);
    }
}