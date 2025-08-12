import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/sub")
public class Sub extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String a = req.getParameter("num1");
		String b = req.getParameter("num2");
		
		int num1 = Integer.parseInt(a);
		int num2 = Integer.parseInt(b);
		int sub = num1-num2;
		PrintWriter pw = res.getWriter();
		pw.println("The answer is: "+sub);
	}
}
