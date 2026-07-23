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

public class OrdinateurServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("form".equals(action)) {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                res.sendRedirect("login");
                return;
            }
            
            List<Modele> modeles = Modele.findAll();
            req.setAttribute("modeles", modeles);

            RequestDispatcher dispatcher = req.getRequestDispatcher("Formulaire.jsp");
            dispatcher.forward(req, res);
            
        } 
        else if ("delete".equals(action)) {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                res.sendRedirect("login");
                return;  
            }
            
            String ordinateurId = req.getParameter("id");
            if (ordinateurId != null && !ordinateurId.isEmpty()) {
                try {
                    int id = Integer.parseInt(ordinateurId);
                    Ordinateur.delete(id);
                } catch (Exception e) {
                    throw new ServletException("Erreur lors de la suppression de l'ordinateur", e);
                }
            }
            res.sendRedirect("ordinateur");
        } 
        else {
            List<Ordinateur> ordinateurs = Ordinateur.findAll();
            req.setAttribute("ordinateurs", ordinateurs);

            RequestDispatcher dispatcher = req.getRequestDispatcher("Liste_ordi.jsp");
            dispatcher.forward(req, res);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login");
            return;
        }

        String ordinateurId = req.getParameter("ordinateur_id");
        String modeleId = req.getParameter("modele_id");
        String ram = req.getParameter("ram");
        String disqueDur = req.getParameter("disque_dur");
        String processeur = req.getParameter("processeur");

        int idModele = Integer.parseInt(modeleId);

        Ordinateur ordi = new Ordinateur(
                idModele,
                Integer.parseInt(ram),
                Integer.parseInt(disqueDur),
                processeur
        );

        if (ordinateurId != null && !ordinateurId.isEmpty()) {
            ordi.setId(Integer.parseInt(ordinateurId));
            Ordinateur.update(ordi);
        } else {
            Ordinateur.save(ordi);
        }

        res.sendRedirect("ordinateur");
    }
}