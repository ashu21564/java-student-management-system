package com.student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "Root@123");

            // 🔎 Check if email already exists
            PreparedStatement check = con.prepareStatement(
                    "SELECT * FROM students WHERE email=?");

            check.setString(1, email);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                out.println("<h2 style='color:red;'>Student with this email already exists!</h2>");
                out.println("<br><a href='addStudent.jsp'>Back</a>");

            } else {

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students(name,email,course) VALUES(?,?,?)");

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, course);

                ps.executeUpdate();

                out.println("<h2 style='color:green;'>Student Added Successfully</h2>");
            }

            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }
}