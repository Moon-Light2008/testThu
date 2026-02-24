package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.travel;
import repository.TravelRepository;

import java.io.IOException;
import java.util.List;

@WebServlet("/travel")
public class TravelServlet extends HttpServlet {

    private final TravelRepository repo = new TravelRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<travel> danhSach = null;
        try {
            danhSach = repo.getAll();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        req.setAttribute("danhSach", danhSach);

        // Lấy thông báo từ URL parameter
        String success = req.getParameter("success");
        if (success != null) {
            if ("add".equals(success)) {
                req.setAttribute("successMessage", "Thêm mới travel thành công!");
            } else if ("update".equals(success)) {
                req.setAttribute("successMessage", "Cập nhật travel thành công!");
            } else if("delete".equals(success)) {
                req.setAttribute("successMessage", "Xóa thành công");
            }
        }

        req.getRequestDispatcher("/WEB-INF/views/list-travel.jsp")
                .forward(req, resp);
    }
}
