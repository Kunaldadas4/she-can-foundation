package contorller;

import java.io.IOException;

import dao.ContactDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Contact;

@WebServlet("/ContactServlet")
public class ContactServlet extends HttpServlet {
    
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String message=req.getParameter("message");
		
		Contact contact=new Contact();
		contact.setName(name);
		contact.setEmail(email);
		contact.setMessage(message);
		
		ContactDAO dao=new ContactDAO();
		int staus=dao.insert(contact);
		System.out.print("Done with message!");
		
		
		
	}
}