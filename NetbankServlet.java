import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class NetbankServlet extends HttpServlet{
	public void service(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
		
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		String cardno = req.getParameter("cardno");
		String bankname = req.getParameter("bankname");
		String name = req.getParameter("name");
		
		ServletContext ctx = getServletContext();
		out.println("<html><body>");
		
		try{
			Connection c = (Connection)ctx.getAttribute("con");
			Statement s = c.createStatement();
			ResultSet rs = s.executeQuery("select * from bank where cardno = '"+cardno+"' and name='"+bankname+"'");
			
			if(rs.next()){
				out.println("<html><body><h1>Thank you For Buying. Happy shopping!!!</h1></body></html>");
				out.println("<html><body><h2>Payment Completed!!!</h2></body></html>");
				res.setHeader("Refresh","4;welcome.html");
			}
			else{
				out.println("<html><body><h2>Invalid Details try again!!!</h2></body></html>");
				res.setHeader("Refresh","3;netbank.html");
			}
		}catch(Exception e){out.println(e);}
		out.println("</body></html>");
	} 
}