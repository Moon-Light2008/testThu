package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.travel;
import repository.TravelRepository;

import java.io.IOException;

@WebServlet("/travel/detail")
public class DetailServlet extends HttpServlet {

    private final TravelRepository repo = new TravelRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        Integer id = Integer.valueOf(idStr);
        travel tra = null;
        try {
            tra = repo.getById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        req.setAttribute("travel", tra);
        req.getRequestDispatcher("/WEB-INF/views/detail-travel.jsp").forward(req, resp);
    }
}
