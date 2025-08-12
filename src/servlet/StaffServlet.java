package servlet;

import model.UserDao;
import model.Staff;

import javax.servlet.annotation.WebServlet;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/StaffServlet")
public class StaffServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDao dao;

    @Override
    public void init() {
        dao = new UserDao();
    }

    // Handle form submissions (Add/Edit)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("Inside StaffServlet POST");
        System.out.println("Action: " + request.getParameter("action"));
        System.out.println("sname: " + request.getParameter("sname"));
        

        if (action == null) {
            response.sendRedirect("ManageStaff.jsp");
            return;
        }

        switch (action.toLowerCase()) {
            case "add":
                addStaff(request, response);
                break;
            case "edit":
                editStaff(request, response);
                break;
            default:
                response.sendRedirect("ManageStaff.jsp");
        }
    }

    private void addStaff(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String sname = request.getParameter("sname");
        String[] selectedServices = request.getParameterValues("services");

        if (sname == null || sname.trim().isEmpty() || selectedServices == null || selectedServices.length == 0) {
            response.sendRedirect("AddStaff.jsp");
            return;
        }

        List<Integer> serviceIds = new ArrayList<>();
        for (String serviceIdStr : selectedServices) {
            try {
                serviceIds.add(Integer.parseInt(serviceIdStr));
            } catch (NumberFormatException e) {
                // Handle invalid serviceId, ignore or redirect with error
                e.printStackTrace();
            }
        }

        Staff staff = new Staff();
        staff.setSname(sname);

        UserDao dao = new UserDao();
        int result = dao.addStaff(staff, serviceIds);

        if (result > 0) {
            response.sendRedirect("ManageStaff.jsp?msg=success");
        } else {
            response.sendRedirect("AddStaff.jsp?msg=error");
        }
    }


    private void editStaff(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int staffId = Integer.parseInt(request.getParameter("staff_id"));
            String sname = request.getParameter("sname");
            String[] selectedServices = request.getParameterValues("services");

            if (sname == null || selectedServices == null || sname.trim().isEmpty()) {
                response.sendRedirect("EditStaff.jsp?staff_id=" + staffId + "&msg=error");
                return;
            }

            Staff staff = new Staff();
            staff.setStaff_id(staffId);
            staff.setSname(sname);

            List<Integer> serviceIds = new ArrayList<>();
            for (String sid : selectedServices) {
                serviceIds.add(Integer.parseInt(sid));
            }

            int result = dao.updateStaff(staff, serviceIds);
            if (result > 0) {
                response.sendRedirect("ManageStaff.jsp?msg=updated");
            } else {
                response.sendRedirect("ManageStaff.jsp?msg=error");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ManageStaff.jsp?msg=error");
        }
    }

    // Handle delete/edit/list requests (GET)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect("ManageStaff.jsp");
            return;
        }

        switch (action.toLowerCase()) {
            case "delete":
                deleteStaff(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "list":
                showStaffList(request, response);
                break;
            default:
                response.sendRedirect("ManageStaff.jsp");
        }
    }

    private void deleteStaff(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int staffId = Integer.parseInt(request.getParameter("staff_id"));
            dao.deleteStaff(staffId);
            response.sendRedirect("ManageStaff.jsp?msg=deleted");
        } catch (NumberFormatException e) {
            response.sendRedirect("ManageStaff.jsp?msg=invalid_id");
        }
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int staffId = Integer.parseInt(request.getParameter("staff_id"));
            Staff staff = dao.getStaffById(staffId);
            if (staff != null) {
                request.setAttribute("staff", staff);
                request.setAttribute("assignedServices", dao.getServiceIdsByStaffId(staffId));
                request.getRequestDispatcher("EditStaff.jsp").forward(request, response);
            } else {
                response.sendRedirect("ManageStaff.jsp?msg=notfound");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("ManageStaff.jsp?msg=invalid_id");
        }
    }

    private void showStaffList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("ManageStaff.jsp");
    }
}
