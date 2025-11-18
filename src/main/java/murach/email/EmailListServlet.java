package murach.email;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import murach.business.User;
import murach.data.UserDB;

public class EmailListServlet extends HttpServlet  {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.jsp";

        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }

        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/index.jsp";    // the "join" page
        }
        else if (action.equals("add")) {
            // get parameters from the request
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String dateOfBirth = request.getParameter("dob");
            String source = request.getParameter("hear");
            String interested = request.getParameter("like");
            String interestedEmail = request.getParameter("email-ann");
            String preferredContact = request.getParameter("contact");

            // Xử lý dữ liệu
            firstName = firstName != null ? firstName.trim() : "";
            lastName = lastName != null ? lastName.trim() : "";
            email = email != null ? email.trim() : "";
            dateOfBirth = dateOfBirth != null ? dateOfBirth.trim() : "";
            source = source != null ? source : "Search engine";
            preferredContact = preferredContact != null ? preferredContact : "email";

            // Kiểm tra dữ liệu không được rỗng
            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                request.setAttribute("error", "Vui lòng điền đầy đủ thông tin bắt buộc!");
                url = "/index.jsp";
            } else {
                // store data in User object
                User user = new User(firstName, lastName, email);
                user.setDateOfBirth(dateOfBirth);
                user.setSource(source);
                user.setInterestedInAnnouncements("on".equals(interested) || "true".equals(interested));
                user.setInterestedInEmailAnnouncements("on".equals(interestedEmail) || "true".equals(interestedEmail));
                user.setPreferredContact(preferredContact);

                // Validate email format
                if (!user.isValidEmail()) {
                    request.setAttribute("error", "Email không hợp lệ!");
                    url = "/index.jsp";
                } else {
                    // save User object in db
                    boolean success = UserDB.insert(user);
                    
                    if (success) {
                        // set User object in request object and set URL
                        request.setAttribute("user", user);
                        url = "/thanks.jsp";   // the "thanks" page
                    } else {
                        // Email already exists
                        request.setAttribute("error", "Email này đã được đăng ký!");
                        url = "/index.jsp";
                    }
                }
            }
        }

        // forward request and response objects to specified URL
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
