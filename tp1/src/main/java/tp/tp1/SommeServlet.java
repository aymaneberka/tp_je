package tp.tp1;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/somme")
public class SommeServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        String m;
        if (n1 == null || n1.isEmpty() || n2 == null || n2.isEmpty()) {
            m = "remplir les deux champs.";
        } else {
            try {
                int a = Integer.parseInt(n1);
                int b = Integer.parseInt(n2);
                int somme = a + b;
                m = "La somme de " + a + " et " + b + " est : " + somme;
            } catch (NumberFormatException e) {
                m = "les valeurs saisies ne sont pas valides.";
            }
        }
        request.setAttribute("message", m);
        RequestDispatcher dispatcher = request.getRequestDispatcher("resultat.jsp");
        dispatcher.forward(request, response);
    }
}
