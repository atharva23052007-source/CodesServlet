
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/rewrite")
public class URLRewritingExample extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        String url = resp.encodeURL("cart");

        out.println("<a href='" + url + "'>View cart</a>");

        resp.sendRedirect(resp.encodeRedirectURL("home"));
    }
}