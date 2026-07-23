package servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import model.User;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String login = req.getParameter("login");
        String motDePasse = req.getParameter("mot_de_passe");

        User user = User.findByLogin(login);

        if (user != null && user.getMotDePasse().equals(motDePasse)) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user.getLogin());
            session.setAttribute("role", user.getRole());
            res.sendRedirect("ordinateur");
        } else {
            req.setAttribute("errorMessage", "Login ou mot de passe incorrect.");
            req.getRequestDispatcher("Login.jsp").forward(req, res);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("Login.jsp").forward(req, res);
    }
    
}
