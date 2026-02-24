package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.travel;
import repository.TravelRepository;

import java.io.IOException;

@WebServlet("/travel/add")
public class AddServlet extends HttpServlet {
    private final TravelRepository travelRepository = new TravelRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/add-travel.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String name = req.getParameter("name");
        String country = req.getParameter("country");
        Integer budget = Integer.parseInt(req.getParameter("budget"));
        Boolean visited = Boolean.parseBoolean(req.getParameter("visited"));



        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Name không được để trống");
            req.getRequestDispatcher("/WEB-INF/views/add-travel.jsp").forward(req, resp);
            return; // dừng lại!
        }



        if (budget < 0){

            req.setAttribute("error", "Budget phải > 0");
            req.getRequestDispatcher("/WEB-INF/views/add-travel.jsp").forward(req, resp);
            return;
        }

        travel tra = new travel();
        tra.setName(name);
        tra.setCountry(country);
        tra.setBudget(budget);
        tra.setVisited(visited);

        try {
            travelRepository.add(tra);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/travel?success=add");

    }

}
