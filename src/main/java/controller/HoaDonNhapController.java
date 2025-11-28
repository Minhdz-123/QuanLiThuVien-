package controller;

import dao.HoaDonNhapDAO;
import dao.NhaCungCapDAO;
import dao.TruyenDAO;
import model.CTHoaDonNhap;
import model.HoaDonNhap;
import model.NhaCungCap;
import model.NhanVien;
import model.Truyen;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(name = "HoaDonNhapController", urlPatterns = {"/nhaptruyen"})
public class HoaDonNhapController extends HttpServlet {

    private HoaDonNhapDAO hdnDAO;
    private NhaCungCapDAO nccDAO;
    private TruyenDAO truyenDAO;
    private static final String NHAP_TRUYEN_PAGE = "GDNhapTruyen.jsp";

    @Override
    public void init() {
        hdnDAO = new HoaDonNhapDAO();
        nccDAO = new NhaCungCapDAO();
        truyenDAO = new TruyenDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Luôn gọi hàm showForm để tải danh sách NCC và Truyện
        showFormNhapTruyen(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "create";
        }

        try {
            switch (action) {
                case "create":
                    taoHoaDonNhap(request, response);
                    break;
                default:
                    showFormNhapTruyen(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }


    private void showFormNhapTruyen(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        List<NhaCungCap> listNCC = nccDAO.getDanhSachNCC();

        List<Truyen> listTruyen = truyenDAO.selectAllTruyen();

        request.setAttribute("listNCC", listNCC);
        request.setAttribute("listTruyen", listTruyen);

        RequestDispatcher dispatcher = request.getRequestDispatcher(NHAP_TRUYEN_PAGE);
        dispatcher.forward(request, response);
    }

    private void taoHoaDonNhap(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        NhanVien nv = (NhanVien) session.getAttribute("auth");

        // Kiểm tra đăng nhập
        if (nv == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // 1. Lấy dữ liệu Hóa đơn chung
        String maHDN = request.getParameter("maHDN");
        int idNhaCungCap = Integer.parseInt(request.getParameter("idNCC"));
        double tongTien = Double.parseDouble(request.getParameter("tongTien")); // Lấy từ JavaScript/Form
        boolean trangThaiThanhToan = request.getParameter("thanhToan") != null; // Checkbox

        // 2. Lấy dữ liệu Chi tiết Hóa đơn (dạng mảng/chuỗi)
        String[] maTruyenArray = request.getParameterValues("maTruyen");
        String[] soLuongArray = request.getParameterValues("soLuong");
        String[] giaNhapArray = request.getParameterValues("giaNhap");

        // Khởi tạo danh sách Chi Tiết Hóa Đơn Nhập
        List<CTHoaDonNhap> listCTHDN = new ArrayList<>();

        // Map mã truyện sang ID Truyện và tạo CTHDN
        if (maTruyenArray != null) {
            for (int i = 0; i < maTruyenArray.length; i++) {
                String maTruyen = maTruyenArray[i];
                int soLuong = Integer.parseInt(soLuongArray[i]);
                double giaNhap = Double.parseDouble(giaNhapArray[i]);

                Truyen truyenHienTai = truyenDAO.selectTruyenByMa(maTruyen);

                if (truyenHienTai != null) {
                    CTHoaDonNhap ct = new CTHoaDonNhap(
                            0, // Sẽ được cập nhật sau khi HDN được tạo
                            truyenHienTai.getId(),
                            soLuong,
                            giaNhap
                    );
                    listCTHDN.add(ct);
                }
            }
        }

        // 3. Tạo Hóa Đơn và gọi DAO (Sử dụng Transaction)
        HoaDonNhap hdn = new HoaDonNhap(
                maHDN,
                idNhaCungCap,
                nv.getId(), // Lấy ID Nhân Viên từ session
                tongTien,
                trangThaiThanhToan
        );

        boolean success = hdnDAO.taoHoaDonNhap(hdn, listCTHDN);

        if (success) {
            request.setAttribute("message", "Tạo Hóa Đơn Nhập thành công!");
        } else {
            request.setAttribute("errorMessage", "Tạo Hóa Đơn Nhập thất bại. Vui lòng kiểm tra Mã HDN hoặc dữ liệu nhập.");
        }

        showFormNhapTruyen(request, response); // Quay lại trang nhập truyện
    }
}