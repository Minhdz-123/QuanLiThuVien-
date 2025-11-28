
package controller;

import dao.HoaDonNhapDAO;
import dao.CTHoaDonNhapDAO;
import model.HoaDonNhap;
import model.CTHoaDonNhap;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/hdn-chitiet"})
public class ChiTietHoaDonNhapController extends HttpServlet {

    private HoaDonNhapDAO hdnDAO;
    private CTHoaDonNhapDAO ctHdnDAO;

    @Override
    public void init() throws ServletException {
        hdnDAO = new HoaDonNhapDAO();
        ctHdnDAO = new CTHoaDonNhapDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            int idHoaDonNhap = Integer.parseInt(request.getParameter("id"));

            HoaDonNhap hdn = hdnDAO.getHoaDonNhapById(idHoaDonNhap);
            List<CTHoaDonNhap> listCT = ctHdnDAO.getCTHoaDonNhapByHoaDonId(idHoaDonNhap);

            if (hdn != null) {
                request.setAttribute("hoaDonNhap", hdn);
                request.setAttribute("chiTietList", listCT);
                RequestDispatcher dispatcher = request.getRequestDispatcher("GDChiTietHoaDonNhap.jsp");
                dispatcher.forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy Hóa Đơn Nhập.");
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Hóa Đơn không hợp lệ.");
        }
    }
}