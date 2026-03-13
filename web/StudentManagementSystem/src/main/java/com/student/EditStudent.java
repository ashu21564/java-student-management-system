package com.student;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/EditStudent")
public class EditStudent extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

int id = Integer.parseInt(request.getParameter("id"));

response.setContentType("text/html");
PrintWriter out = response.getWriter();

try {

Class.forName("com.mysql.cj.jdbc.Driver");

Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/studentdb",
"root",
"Root@123");

PreparedStatement ps = con.prepareStatement(
"SELECT * FROM students WHERE id=?");

ps.setInt(1, id);

ResultSet rs = ps.executeQuery();

if(rs.next()){

out.println("<h2>Edit Student</h2>");
out.println("<form action='UpdateStudent' method='post'>");

out.println("<input type='hidden' name='id' value='"+rs.getInt("id")+"'>");

out.println("Name:<br>");
out.println("<input type='text' name='name' value='"+rs.getString("name")+"'><br>");

out.println("Email:<br>");
out.println("<input type='text' name='email' value='"+rs.getString("email")+"'><br>");

out.println("Course:<br>");
out.println("<input type='text' name='course' value='"+rs.getString("course")+"'><br><br>");

out.println("<input type='submit' value='Update Student'>");

out.println("</form>");
}

}catch(Exception e){
out.println(e);
}

}
}