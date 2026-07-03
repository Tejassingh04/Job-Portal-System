package com.jobportal.servlet;

import java.io.IOException;
import java.util.List;
import com.jobportal.dao.ApplicationDAO;
import com.jobportal.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MyApplicationsServlet")
public class MyApplicationsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int userId = 1;

        ApplicationDAO dao = new ApplicationDAO();

        List<Application> applications =
                dao.getApplicationsByUserId(userId);

        request.setAttribute("applications", applications);

        request.getRequestDispatcher("myapplications.jsp")
               .forward(request, response);
    }
}
