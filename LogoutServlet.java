import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class LogoutServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();

        out.println("<html><body>");

        HttpSession session = req.getSession(false);

        if (session != null) {

            String userId = (String) session.getAttribute("userId");
            try {

                ServletContext ctx = getServletContext();
                Connection c = (Connection) ctx.getAttribute("con");
                if (c != null && userId != null) {
                    String sql = "update cust set loginStatus = 'F' where userId = ?";
                    PreparedStatement ps = c.prepareStatement(sql);
                    ps.setString(1, userId);
                    ps.executeUpdate();
                    ps.close();
                }
            } catch (Exception e) {
                out.println(e);
                System.out.println(e);
            }
            session.invalidate();
        }

        RequestDispatcher rd = req.getRequestDispatcher("/index.html");
        rd.include(req, res);

        out.println("</body></html>");
    }
}