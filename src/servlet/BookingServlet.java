package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.UserDao;
import model.Staff;
import model.AddServices;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {
    private UserDao dao;

    @Override
    public void init() {
        dao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Staff> staffList = dao.getAllStaff();
        request.setAttribute("staffList", staffList);

        // Also get list of services if needed
        

        request.getRequestDispatcher("AddBookingForm.jsp").forward(request, response);
    }
}
