package com.student;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ViewStudents")
public class ViewStudents extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Students</title>");

        out.println("<style>");

        out.println("body{font-family:Arial, Helvetica, sans-serif;background:#f4f6f9;margin:0;}");

        out.println(".navbar{background:#333;padding:14px;}");
        out.println(".navbar a{color:white;margin-right:20px;text-decoration:none;font-weight:bold;font-size:16px;}");
        out.println(".navbar a:hover{color:#4CAF50;}");

        out.println("h2{text-align:center;margin-top:30px;}");

        out.println("table{border-collapse:collapse;width:70%;margin:auto;margin-top:25px;background:white;box-shadow:0 0 10px rgba(0,0,0,0.1);}");

        out.println("th,td{padding:12px;text-align:center;border-bottom:1px solid #ddd;}");

        out.println("th{background:#4CAF50;color:white;font-size:16px;}");

        out.println("tr:hover{background:#f2f2f2;}");

        out.println(".editBtn{color:white;background:#4CAF50;padding:6px 12px;border-radius:4px;text-decoration:none;font-size:14px;}");
        out.println(".editBtn:hover{background:#45a049;}");

        out.println(".deleteBtn{color:white;background:#e74c3c;padding:6px 12px;border-radius:4px;text-decoration:none;font-size:14px;}");
        out.println(".deleteBtn:hover{background:#c0392b;}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");

        // Navbar
        out.println("<div class='navbar'>");
        out.println("<a href='index.html'>Home</a>");
        out.println("<a href='addStudent.html'>Add Student</a>");
        out.println("<a href='ViewStudents'>View Students</a>");
        out.println("</div>");

        out.println("<h2>Student List</h2>");
        
        out.println("<div style='text-align:center;margin-bottom:20px;'>");
        out.println("<form action='ViewStudents' method='get'>");
        out.println("<input type='text' name='search' placeholder='Search student by name...' style='padding:8px;width:250px;'>");
        out.println("<input type='submit' value='Search' style='padding:8px 15px;background:#4CAF50;color:white;border:none;'>");
        out.println("</form>");
        out.println("</div>");

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Course</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");

        String search = request.getParameter("search");
        
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "Root@123");

            Statement st = con.createStatement();

            ResultSet rs;

            if(search != null && !search.trim().equals("")){
                rs = st.executeQuery("SELECT * FROM students WHERE name LIKE '%"+search+"%' ORDER BY id ASC");
            }else{
                rs = st.executeQuery("SELECT * FROM students ORDER BY id ASC");
            }

            while (rs.next()) {

                int id = rs.getInt("id");

                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("course") + "</td>");

                out.println("<td>");

                out.println("<a class='editBtn' href='EditStudent?id=" + id + "'>Edit</a> ");

                out.println("<a class='deleteBtn' href='DeleteStudentServlet?id=" + id + "' onclick=\"return confirm('Are you sure you want to delete this student?')\">Delete</a>");

                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            con.close();

        } catch (Exception e) {
            out.println("<p style='color:red;text-align:center;'>Error: " + e + "</p>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}