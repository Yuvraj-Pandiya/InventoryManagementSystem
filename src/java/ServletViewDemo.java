

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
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
public class ServletViewDemo extends HttpServlet {
    public void doGet(HttpServletRequest request , HttpServletResponse response)throws IOException,ServletException 
    {
        PrintWriter out = response.getWriter();
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///yuvidb","root","root");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from inventory");
            out.println("<table cellpadding =\"10\">");
                out.println("<tr>");
                out.println("<th>Product_name</th>");
                out.println("<th>Product_Quantity</th>");
                out.println("<th>Product_Price</th> ");
                out.println("</tr>");
            while(rs.next())
            {
                String s1 = rs.getString(1);
                String s2 = rs.getString(2);
                String s3 = rs.getString(3);
                out.println("<tr><td>"+s1+"</td><td>"+s2+"</td><td>"+s3+"</td></tr>");
            }
            out.println("</table>");
            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
        out.println("<html>");
        out.println("<body>");
        out.println("<h3>Available Data</h3>");
        out.println("<h2>Click to visit Home page <a href=\"homepage.html\"> Back </a></h2>");   
        out.println("</body>");
        out.println("</html>");
    }
}
