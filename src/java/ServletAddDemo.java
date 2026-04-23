

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Yuvraj Pandiya
 */
public class ServletAddDemo extends HttpServlet {
    public void doGet(HttpServletRequest request , HttpServletResponse response)throws IOException,ServletException 
    {
        PrintWriter out = response.getWriter();
        
        String s1 = request.getParameter("p");
        String s2 = request.getParameter("q");
        String s3 = request.getParameter("pr");
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///yuvidb","root","root");
            Statement st = con.createStatement();
            st.executeUpdate("insert into inventory values('"+s1+"','"+s2+"','"+s3+"')");
            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
        out.println("<html>");
        out.println("<body>");
        out.println("<h3>Inserted</h3>");
        out.println("<h2>Click to go to Home page <a href=\"homepage.html\"> Back </a></h2>");
        out.println("<h2>Want to add again <a href=\"adddemo.html\"> Add-More-Product </a></h2>");
        
        out.println("</body>");
        out.println("</html>");
    }
}
