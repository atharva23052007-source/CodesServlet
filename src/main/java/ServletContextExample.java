
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/context")
public class ServletContextExample extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        ServletContext ctx = getServletContext();

        String app = ctx.getInitParameter("appName");

        resp.getWriter().println("Application: " + app);
        resp.getWriter().println("Server: " + ctx.getServerInfo());
        resp.getWriter().println("Real path: " + ctx.getRealPath("/"));

        ctx.log("ServletContextExample was called");
    }
}