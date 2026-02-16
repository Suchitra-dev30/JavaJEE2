import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/RegisterAction")
public class RegisterAction extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fullName=request.getParameter("fname");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String phoneno=request.getParameter("phoneno");
		String gender=request.getParameter("gender");
		String language=request.getParameter("Language");
		String Country=request.getParameter("Country");
		String datalist=request.getParameter("datalist");
		String dob=request.getParameter("dob");
		String address=request.getParameter("address");
		String file=request.getParameter("file");
		String website=request.getParameter("website");
		String color=request.getParameter("color");
		String quantity=request.getParameter("quantity");
		String search=request.getParameter("search");
		String range=request.getParameter("range");
		String time=request.getParameter("time");
		String datetime=request.getParameter("datetime");
		String phone=request.getParameter("phone");
		
		PrintWriter out=response.getWriter();
		
		out.println(fullName);
		out.println(email);
		out.println(password);
		out.println(phoneno);
		out.println(gender);
		out.println(language);
		out.println(Country);
		out.println(datalist);
		out.println(dob);
		out.println(address);
		out.println(file);
		out.println(website);
		out.println(color);
		out.println(quantity);
		out.println(search);
		out.println(range);
		out.println(time);
		out.println(datetime);
		out.println(phone);
		
	}

}