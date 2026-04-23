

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
public class ServletUpdateDemo extends HttpServlet {
    public void doGet(HttpServletRequest request , HttpServletResponse response)throws IOException,ServletException 
    {
        PrintWriter out = response.getWriter();
        
        String s1 = request.getParameter("p");
        String s2 = request.getParameter("q");
        String s3 = request.getParameter("pr");
        int x=0;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///yuvidb","root","root");
            Statement st = con.createStatement();
            x = st.executeUpdate("update inventory set quantity='"+s2+"',price='"+s3+"' where product_name = '"+s1+"'");
            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
        out.println("<html>");
        out.println("<body>");
        if(x==0){
        out.println("<h3>Data Not Found</h3>");
        out.println("<h2>Enter Correct Data To Update again Press<a href=\"updatedemo.html\"> Delete-Product </a></h2>");
        }
        else
        {
        out.println("<h3>Updated Succesfully</h3>");
        out.println("<h2>Want to Update again <a href=\"updatedemo.html\"> Update </a></h2>");
        }
        
        out.println("<h2>Click to go to Home page <a href=\"homepage.html\"> Back </a></h2>");
        
        out.println("</body>");
        out.println("</html>");
    }
}
