import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class FeedbackServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String department = request.getParameter("department");
        String rating = request.getParameter("rating");
        String message = request.getParameter("message");

        // Forward data to JSP
        request.setAttribute("name", name);
        request.setAttribute("email", email);
        request.setAttribute("phone", phone);
        request.setAttribute("department", department);
        request.setAttribute("rating", rating);
        request.setAttribute("message", message);

        RequestDispatcher rd = request.getRequestDispatcher("feedback.jsp");
        rd.forward(request, response);
    }
}