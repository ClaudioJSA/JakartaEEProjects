package br.edu.ifnmg.aluno.cjsa.claudioalcantaraapp1.resources;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculadora")
public class CalculadoraServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            double n1 = Double.parseDouble(req.getParameter("num1"));
            double n2 = Double.parseDouble(req.getParameter("num2"));

            Calculadora calc = new Calculadora(n1, n2);

            out.println("<h2>Resultados:</h2>");
            out.println("Soma: " + calc.soma() + "<br>");
            out.println("Subtração: " + calc.subtracao() + "<br>");
            out.println("Multiplicação: " + calc.multiplicacao() + "<br>");
            Double div = calc.divisao();
            if (div == null)
                out.println("Divisão: não é possível dividir por zero.<br>");
            else
                out.println("Divisão: " + div + "<br>");

        } catch (Exception e) {
            out.println("<p>Entrada inválida. Por favor, insira números.</p>");
        }
    }
}
