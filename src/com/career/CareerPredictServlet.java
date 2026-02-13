package com.career;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/predict")
public class CareerPredictServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cgpaStr = request.getParameter("cgpa");
        String skill = request.getParameter("skill");
        String[] interests = request.getParameterValues("interest");

        String errorMessage = "";
        double cgpa = 0.0;

        try {
            cgpa = Double.parseDouble(cgpaStr);
            if (cgpa < 0 || cgpa > 10) {
                errorMessage += "CGPA must be between 0 and 10.<br>";
            }
        } catch (NumberFormatException e) {
            errorMessage += "CGPA must be a valid number.<br>";
        }

        if (skill == null || skill.isEmpty()) {
            errorMessage += "Please select your primary skill.<br>";
        }

        if (!errorMessage.isEmpty()) {
            request.setAttribute("errorMessage", errorMessage);
            request.getRequestDispatcher("index.html").forward(request, response);
            return;
        }

        String prediction = "";
        switch (skill.toLowerCase()) {
            case "coding" -> prediction = "You can pursue a career as a Software Developer or AI Engineer.";
            case "analytics" -> prediction = "You can pursue a career as a Data Scientist or Business Analyst.";
            case "communication" -> prediction = "You can pursue roles in Management, HR, or Consulting.";
            case "design" -> prediction = "You can pursue a career as a UI/UX Designer or Graphic Designer.";
            case "ai" -> prediction = "You can pursue a career in AI / Machine Learning.";
            case "marketing" ->
                prediction = "You can pursue a career in Marketing, Digital Marketing, or Brand Management.";
            default -> prediction = "Explore your strengths and interests for a suitable career.";
        }

        request.setAttribute("prediction", prediction);
        if (interests != null) {
            request.setAttribute("interests", String.join(", ", interests));
        } else {
            request.setAttribute("interests", "None selected");
        }

        request.getRequestDispatcher("result.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h2>Servlet GET working ✔</h2>");
    }
}
