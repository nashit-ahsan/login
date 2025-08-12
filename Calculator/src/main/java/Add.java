import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/add")
public class Add extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		
		   try {
	            int num1 = Integer.parseInt(req.getParameter("num1"));
	            int num2 = Integer.parseInt(req.getParameter("num2"));
	            int sum = num1 + num2;

	            req.setAttribute("result", sum);
	        } catch (NumberFormatException e) {
	            req.setAttribute("result", "Invalid input");
	        }

		RequestDispatcher rs = req.getRequestDispatcher("/add.jsp");
		rs.include(req, res);
		
		
	}
}
