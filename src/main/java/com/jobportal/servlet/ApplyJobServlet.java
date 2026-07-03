package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ApplyJobServlet")
public class ApplyJobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int jobId = Integer.parseInt(request.getParameter("jobId"));

        int userId = 1;

        Application app = new Application();

        app.setUserId(userId);
        app.setJobId(jobId);
        app.setStatus("Applied");

        ApplicationDAO dao = new ApplicationDAO();

        boolean status = dao.applyJob(app);

        if(status) {
            response.getWriter().println("Application Submitted Successfully");
        } else {
            response.getWriter().println("Application Failed");
        }
    }
}