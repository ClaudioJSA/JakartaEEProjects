package br.edu.ifnmg.aluno.cjsa.claudioalcantaraapp1.resources;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/distancia")
public class DistanciaServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            double x1 = Double.parseDouble(req.getParameter("x1"));
            double y1 = Double.parseDouble(req.getParameter("y1"));
            double x2 = Double.parseDouble(req.getParameter("x2"));
            double y2 = Double.parseDouble(req.getParameter("y2"));

            Ponto p1 = new Ponto(x1, y1);
            Ponto p2 = new Ponto(x2, y2);

            double dist = Ponto.distancia(p1, p2);

            out.println("<h2>Distância calculada: " + dist + "</h2>");

        } catch (NumberFormatException e) {
            out.println("<p>Entrada inválida. Por favor, insira números.</p>");
        }
    }
}
