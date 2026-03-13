package com.student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/UpdateStudent")
public class UpdateStudent extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

int id = Integer.parseInt(request.getParameter("id"));
String name = request.getParameter("name");
String email = request.getParameter("email");
String course = request.getParameter("course");

try{

Class.forName("com.mysql.cj.jdbc.Driver");

Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/studentdb",
"root",
"Root@123");

PreparedStatement ps = con.prepareStatement(
"UPDATE students SET name=?, email=?, course=? WHERE id=?");

ps.setString(1, name);
ps.setString(2, email);
ps.setString(3, course);
ps.setInt(4, id);

ps.executeUpdate();

con.close();

}catch(Exception e){
e.printStackTrace();
}

response.sendRedirect("ViewStudents");
}
}