package controller;

import dao.NhaCungCapDAO;
import dao.HoaDonNhapDAO;
import model.NhaCungCap;
import model.HoaDonNhap;

// ... (Các imports khác) ...
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/ncc-chitiet"})
public class ChiTietNhaCungCapController extends HttpServlet {

    private NhaCungCapDAO nccDAO;
    private HoaDonNhapDAO hdnDAO;

    @Override
    public void init() throws ServletException {
        nccDAO = new NhaCungCapDAO();
        hdnDAO = new HoaDonNhapDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            int idNCC = Integer.parseInt(request.getParameter("id"));

            NhaCungCap ncc = nccDAO.getNhaCungCapById(idNCC);
            List<HoaDonNhap> lichSuNhap = hdnDAO.getHoaDonNhapByNhaCungCapId(idNCC);

            if (ncc != null) {
                request.setAttribute("nhaCungCap", ncc);
                request.setAttribute("lichSuNhap", lichSuNhap);
                RequestDispatcher dispatcher = request.getRequestDispatcher("GDChiTietNhaCungCap.jsp");
                dispatcher.forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy Nhà Cung Cấp");
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Nhà Cung Cấp không hợp lệ.");
        }
    }
}