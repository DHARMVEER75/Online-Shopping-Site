import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class LoginFilter implements Filter{
	
	FilterConfig config;
	public void init(FilterConfig config)throws ServletException{
		this.config=config;
	}
	public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException{
		String userId = req.getParameter("userId");
		String pass = req.getParameter("pass");
		
		PrintWriter out = res.getWriter();
		ServletContext ctx = config.getServletContext();
		out.println("<html><body>");
		try{
			Connection c = (Connection)ctx.getAttribute("con");
			Statement s = c.createStatement();
			ResultSet rs = s.executeQuery("select * from cust where userId = '"+userId+"' and pass = '"+pass+"'");
			
			if(rs.next()){
				if(rs.getString("loginStatus").equals("F")){
					s.executeUpdate("update cust set loginStatus='T' where userId = '"+userId+"' and pass = '"+pass+"'");
					chain.doFilter(req,res);
					HttpServletResponse rss = (HttpServletResponse)res;
					rss.setHeader("Refresh","0;welcome.html");
				}else{
					out.println("<h2>User Already Logged In</h2>");
					HttpServletResponse rss = (HttpServletResponse)res;
					rss.setHeader("Refresh","4;index.html");
				}
			}else{
				out.println("<h2>User Not Registered</h2><br><br>");
				out.println("<h2>Register page loading.......</h2>");
				HttpServletResponse rss = (HttpServletResponse)res;
				rss.setHeader("Refresh","2;register.html");
				// RequestDispatcher rd = req.getRequestDispatcher("/register.html");
				// rd.forward(req,res);
			}
		}catch(Exception e){
			out.println(e);
		}
		out.println("</body></html>");
	} 
	
	public void destroy(){
	
	}
}