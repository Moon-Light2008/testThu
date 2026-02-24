package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import repository.TravelRepository;

import java.io.IOException;

@WebServlet("/travel/delete")
public class deleteServlet extends HttpServlet {
    private final TravelRepository repo = new TravelRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        Integer id = Integer.valueOf(idStr);
        try {
            repo.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/travel?success=delete");
    }
}
