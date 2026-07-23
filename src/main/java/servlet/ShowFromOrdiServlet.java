package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Modele;
import model.Ordinateur;

public class ShowFromOrdiServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login");
            return;
        }
        
        String idParam = req.getParameter("id");
        List<Modele> modeles = Modele.findAll();
        req.setAttribute("modeles", modeles);

        if (idParam != null && !idParam.isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                Ordinateur ordi = Ordinateur.findById(id);
                if (ordi != null) {
                    req.setAttribute("ordinateur", ordi);
                }
            } catch (NumberFormatException ignored) {
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("Formulaire.jsp");
        dispatcher.forward(req, res);
    }
}
