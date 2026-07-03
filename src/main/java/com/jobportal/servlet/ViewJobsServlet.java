package com.jobportal.servlet;

import java.io.IOException;
import java.util.List;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewJobs")
public class ViewJobsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        JobDAO dao = new JobDAO();

        List<Job> jobs = dao.getAllJobs();

        request.setAttribute("jobs", jobs);

        request.getRequestDispatcher("jobs.jsp")
               .forward(request, response);
    }
}
