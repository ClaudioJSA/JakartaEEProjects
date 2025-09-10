package br.edu.ifnmg.aluno.cjsa.claudioalcantaraapp1.resources;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/imc")
public class ImcServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            double peso = Double.parseDouble(req.getParameter("peso"));
            double altura = Double.parseDouble(req.getParameter("altura"));

            String resultado = Imc.calcular(peso, altura);

            out.println("<h2>" + resultado + "</h2>");

        } catch (NumberFormatException e) {
            out.println("<p>Entrada inválida. Por favor, insira números.</p>");
        }
    }
}
