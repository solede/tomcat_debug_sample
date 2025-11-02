package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class AppServletTest {

    private AppServlet appServlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private StringWriter sw;
    private PrintWriter pw;

    @BeforeEach
    public void setUp() throws Exception {
        appServlet = new AppServlet();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);

        sw = new StringWriter();
        pw = new PrintWriter(sw);
        // HttpServletResponse.getWriter() throws IOException, so setup method declares throws
        when(response.getWriter()).thenReturn(pw);
    }

    @Test
    public void testDoGet() throws ServletException, IOException {
        when(request.getParameter("name")).thenReturn("World");

        appServlet.doGet(request, response);
        pw.flush();

        verify(response).setContentType("text/html");
        String output = sw.toString();
        assertTrue(output.contains("<h1>Hello from AppServlet</h1>"), "Expected greeting from servlet");
    }
}