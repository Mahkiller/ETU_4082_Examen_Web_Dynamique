package servlet;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.VoirEtatjour;

public class VoirEtatServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String dateParam = req.getParameter("date");
        String sqlDate = null;

        if (dateParam != null && !dateParam.isEmpty()) {
            if (dateParam.matches("\\d{2}/\\d{2}/\\d{2}")) {
                String[] parts = dateParam.split("/");
                sqlDate = "20" + parts[2] + "-" + parts[1] + "-" + parts[0];
            } else {
                sqlDate = dateParam;
            }
        }

        if (sqlDate != null) {
            Map<String, Integer> etatCounts = VoirEtatjour.countByEtat(sqlDate);
            req.setAttribute("etatCounts", etatCounts);
            req.setAttribute("date", dateParam);

            List<VoirEtatjour> etats = VoirEtatjour.findByDate(sqlDate);
            req.setAttribute("etats", etats);

            String selectedEtatId = req.getParameter("etatId");
            if (selectedEtatId != null && !selectedEtatId.isEmpty()) {
                int etatId = Integer.parseInt(selectedEtatId);
                Map<String, Integer> panneCounts = VoirEtatjour.countPanneByEtat(sqlDate, etatId);
                req.setAttribute("panneCounts", panneCounts);
                req.setAttribute("selectedEtatId", etatId);
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("VoirEtat.jsp");
        dispatcher.forward(req, res);
    }
}
