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
import java.util.List;

@WebServlet(name = "ThongKeNCCController", urlPatterns = {"/thongke-ncc"})
public class ThongKeNCCController extends HttpServlet {

    private NhaCungCapDAO nccDAO;
    private static final String THONG_KE_PAGE = "GDThongKeNCC.jsp";

    @Override
    public void init() throws ServletException {
        nccDAO = new NhaCungCapDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");


        List<NhaCungCap> listThongKe = nccDAO.thongKeNCCTheoChiPhi();


        request.setAttribute("listThongKe", listThongKe);


        RequestDispatcher dispatcher = request.getRequestDispatcher(THONG_KE_PAGE);
        dispatcher.forward(request, response);
    }
}