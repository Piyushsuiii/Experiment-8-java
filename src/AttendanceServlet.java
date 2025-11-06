package src;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String status = req.getParameter("status");

        out.println("<h2>Attendance Submitted</h2>");
        out.println("<p>Student: " + name + "</p>");
        out.println("<p>Status: " + status + "</p>");
    }
}
