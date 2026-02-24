package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.travel;
import repository.TravelRepository;

import java.io.IOException;

@WebServlet("/travel/edit")
public class UpdateServlet extends HttpServlet {
    private final TravelRepository repo = new TravelRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        int id = Integer.valueOf(idStr);
        travel tra = null;
        try {
            tra = repo.getById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        req.setAttribute("travel", tra);
        req.getRequestDispatcher("/WEB-INF/views/edit-travel.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String idStr = req.getParameter("id");
        Integer id = Integer.parseInt(idStr);
        String name = req.getParameter("name");
        String country = req.getParameter("country");
        Integer budget  = Integer.valueOf(req.getParameter("budget"));
        Boolean visited = Boolean.valueOf(req.getParameter("visited"));

        travel tra = new travel();
        tra.setId(id);
        tra.setName(name);
        tra.setCountry(country);
        tra.setBudget(budget);
        tra.setVisited(visited);

        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Name không được để trống");
            req.setAttribute("travel", tra);
            req.getRequestDispatcher("/WEB-INF/views/edit-travel.jsp").forward(req, resp);
            return; // dừng lại!
        }



        if (budget < 0){
            req.setAttribute("error", "Budget phải > 0");
            req.setAttribute("travel", tra);
            req.getRequestDispatcher("/WEB-INF/views/edit-travel.jsp").forward(req, resp);
            return;
        }

        try {
            repo.update(tra);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        resp.sendRedirect(req.getContextPath() + "/travel?success=update");
    }
}
