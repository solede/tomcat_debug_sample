package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AppServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        // If caller passes ?debug=1, pause briefly to allow attaching a debugger / setting breakpoints
        String debugParam = request.getParameter("debug");
        if ("1".equals(debugParam)) {
            System.out.println("[AppServlet] debug=1 requested — pausing up to 60s for debugger attach...");
            try {
                // Sleep a short time to allow developer to attach debugger and set breakpoints
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello from AppServlet2</h1>");
        out.println("</body></html>");
    }
}