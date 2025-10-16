/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author divya
 */
public class Forgetpassworda extends HttpServlet {
     @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        PrintWriter out=resp.getWriter();

   String email=req.getParameter("txt_email");  
       String password=req.getParameter("txt_password");  
       String confirmpassword=req.getParameter("txt_cpassword");  
       
        String event=req.getParameter("btn_submit");
        
        out.println(email);
        out.println(password);
        out.println(confirmpassword);
        
        database db=new database();
       out.println(db.ConnectDB());
      
        
        if(event.equals("UPDATE"))
        {
         String sql="update tbl_asignup set a_password='"+password+"',c_password='"+confirmpassword+"' where a_email='"+email+"'";
           String result=(db.Query(sql, "Category Updated Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='adminlogin.jsp';");
            out.println("</script>");
        }
        

    }  
}
