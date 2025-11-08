package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class CalculatorServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        String op = request.getParameter("op");

        if (n1 == null || n2 == null || op == null) {
            out.println("<h3>Enter all values!</h3>");
            return;
        }

        double num1 = Double.parseDouble(n1);
        double num2 = Double.parseDouble(n2);
        double result = 0;

        switch (op) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/": 
                if (num2 == 0) {
                    out.println("<h3>Error: Division by zero!</h3>");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                out.println("<h3>Invalid operator!</h3>");
                return;
        }

        out.println("<h2>Result: " + result + "</h2>");
    }
}

