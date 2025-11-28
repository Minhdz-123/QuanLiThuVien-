package controller;

import dao.NhanVienDAO;
import model.NhanVien;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "RegisterController", urlPatterns = {"/register"})
public class RegisterController extends HttpServlet {

    private NhanVienDAO nhanVienDAO;

    @Override
    public void init() {
        nhanVienDAO = new NhanVienDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String username = request.getParameter("userName");
        String pass = request.getParameter("password");
        String roleMacDinh = "user";


        if (nhanVienDAO.checkUsernameExists(username)) {
            request.setAttribute("errorMessage", "Tên đăng nhập đã tồn tại!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }


        NhanVien nvMoi = new NhanVien(null, roleMacDinh, username, pass);
        boolean thanhCong = nhanVienDAO.createNhanVien(nvMoi);

        if (thanhCong) {

            request.setAttribute("successMessage", "Tạo tài khoản thành công! Vui lòng đăng nhập.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {

            request.setAttribute("errorMessage", "Đăng ký thất bại do lỗi hệ thống.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}