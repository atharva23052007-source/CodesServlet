
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/session")
public class SessionExample extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        String username = "asha";

        session.setAttribute("user", username);
        session.setMaxInactiveInterval(15 * 60);

        HttpSession s = req.getSession(false);

        if (s != null && s.getAttribute("user") != null) {
            String user = (String) s.getAttribute("user");

            resp.getWriter().println("Welcome " + user);
        }
    }
}