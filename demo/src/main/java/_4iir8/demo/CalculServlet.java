package _4iir8.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/calcul")
public class CalculServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        String message;
        if (n1 == null || n1.isEmpty() || n2 == null || n2.isEmpty()) {
            message = "remplir les deux champs.";
        } else {
            try {
                int a = Integer.parseInt(n1);
                int b = Integer.parseInt(n2);
                int somme = a + b;
                message = "La somme de " + a + " et " + b + " est : " + somme;
            } catch (NumberFormatException e) {
                message = "les valeurs saisies ne sont pas valides.";
            }
        }
        request.setAttribute("message", message);
        RequestDispatcher dispatcher = request.getRequestDispatcher("resultat.jsp");
        dispatcher.forward(request, response);
    }
}
