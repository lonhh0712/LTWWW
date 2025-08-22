package fit.iuh.se.bai1;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

//@WebServlet(name = "IndexServlet",
//        urlPatterns = {"/index", "/index1"},
//        initParams = {
//        @WebInitParam(name = "username", value = "001"),@WebInitParam(name = "email", value = "001@gmail")
//        }
//)
public class IndexServlet extends HttpServlet {
    private String username;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        username = config.getInitParameter("username");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        PrintWriter writer = resp.getWriter();
        writer.println("<html><body>");
        writer.println("<h1>bai1</h1>");
        writer.println("<h3>Username: "+ username + "</h3>");
        writer.println("<h3>Email: "+ this.getServletConfig().getInitParameter("email")+"</h3>");
        writer.println("<h3>AppName: "+ this.getServletContext().getInitParameter("appName")+"</h3>");
        writer.println("</body></html>");
        writer.flush();
        writer.close();
    }
}
