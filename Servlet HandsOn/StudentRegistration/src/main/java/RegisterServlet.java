

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("studentName");
		String course = request.getParameter("course");
		String[] addon = request.getParameterValues("addons");
		
		int totalFee = 0;
		
		switch(course) {
		case "Java" : totalFee = 7000;
		              break;
		case "Python" : totalFee = 5000;
                      break;
		case "Web Development" : totalFee = 11000;
		              break;
		case "Data Structures" : totalFee = 9000;
		
		}
		
		if(addon != null) {
			for(String add : addon) {
				
				if(add.equals("Lab Access"))
					totalFee += 500;
				
				if(add.equals("Lab Access"))
					totalFee += 300;
			}
		}
		
		PrintWriter out = response.getWriter();
		 out.println("<html><body>");

	        out.println("<h2>Registration Successful!</h2>");

	        out.println("<div style='border:1px solid gray;padding:20px;width:300px'>");

	        out.println("<h3>Student Summary</h3>");

	        out.println("<p>Name: " + name + "</p>");
	        out.println("<p>Course: " + course + "</p>");

	        out.println("<p>Add-ons:</p>");

	        if (addon != null) {
	            for (String add : addon) {
	                out.print("<p>" + add + "</p>");
	            }
	        }

	        out.println("<h3>Total Fee: &#8377;" + totalFee + "</h3>");

	        out.println("</div>");

	        out.println("<br><a href='register'>Reset / Try Another</a>");

	        out.println("</body></html>");
		
		
		
}
}
