package servlet;

import model.Customer;
import model.UserDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/CustomerServlet")
public class CustomerServlet extends HttpServlet {
    private UserDao dao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String username = req.getParameter("username");
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");

        Customer c = new Customer();
        c.setId(id);
        c.setUsername(username);
        c.setFullName(name);
        c.setEmail(email);
        c.setPhone(phone);

        boolean updated = dao.updateCustomer(c);
        if (updated) {
            resp.sendRedirect("managecustomer.jsp?msg=Customer updated successfully");
        } else {
            resp.getWriter().println("Update failed");
        }
    }
}
