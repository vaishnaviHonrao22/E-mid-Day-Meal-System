/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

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

/**
 *
 * @author divya
 */
public class Adminlogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      PrintWriter out=resp.getWriter();
       String email=req.getParameter("txt_email");  
       String password=req.getParameter("txt_password");  
       String event=req.getParameter("btn_submit");
       out.println(email);
       out.println(password);
      
       
        
       	Connection cn=null;
        Statement st=null;
        if(event.equals("LOGIN"))
        {
            try
            {
                Class.forName("com.mysql.jdbc.Driver");
                cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/new_emiddaymeal","root","root");
                st=cn.createStatement();
                String sql="select * from tbl_asignup where a_email='"+email+"' and a_password='"+password+"'";
                ResultSet rs=st.executeQuery(sql);
                if(rs.next())
                {
                    resp.sendRedirect("addcategory.jsp");
                }
                else
                {
                    out.println("Login Failed");
                }
                
            }catch(Exception ex)
            {
                out.println(ex.toString());
            }
        }
    }

   
}
