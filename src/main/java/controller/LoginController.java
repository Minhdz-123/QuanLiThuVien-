package controller;

import dao.NhanVienDAO;
import model.NhanVien;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "LoginController", urlPatterns = {"/login"})
public class LoginController extends HttpServlet {

    private NhanVienDAO nhanVienDAO;

    @Override
    public void init() {
        nhanVienDAO = new NhanVienDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String pass = request.getParameter("password");

        NhanVien nhanVien = nhanVienDAO.checkLogin(username, pass);

        if (nhanVien != null) {
            // Đăng nhập thành công
            // Lưu thông tin người dùng vào Session
            HttpSession session = request.getSession();
            session.setAttribute("auth", nhanVien);


            response.sendRedirect(request.getContextPath() + "/GDChinh.jsp");
        } else {
            // Đăng nhập thất bại
            request.setAttribute("errorMessage", "Sai tên đăng nhập hoặc mật khẩu!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
            dispatcher.forward(request, response);
        }
    }
}