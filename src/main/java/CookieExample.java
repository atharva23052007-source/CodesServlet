
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/cookie")
public class CookieExample extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        // Create and send
        Cookie c = new Cookie("username", "asha");
        c.setMaxAge(7 * 24 * 60 * 60);
        c.setPath("/");
        c.setHttpOnly(true);

        resp.addCookie(c);

        // Read
        Cookie[] cookies = req.getCookies();

        if (cookies != null) {
            for (Cookie k : cookies) {
                if (k.getName().equals("username")) {
                    System.out.println("Welcome back " + k.getValue());
                }
            }
        }

        // Delete
        Cookie del = new Cookie("username", "");
        del.setMaxAge(0);

        resp.addCookie(del);
    }
}