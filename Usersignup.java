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
public class Usersignup extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    PrintWriter out=resp.getWriter();
     
       String fullname=req.getParameter("txt_fullname"); 
       String email=req.getParameter("txt_email"); 
        String address=req.getParameter("txt_address"); 
         String contact=req.getParameter("txt_contact"); 
          String password=req.getParameter("txt_password"); 
           String cpassword=req.getParameter("txt_cpassword");
           String event=req.getParameter("btn_submit");
           
           out.println(fullname);
           out.println(email);
           out.println(address);
           out.println(contact);
           out.println(password);
           out.println(cpassword);
           
            database db=new database();
           out.println(db.ConnectDB());
             if(event.equals("SIGNUP"))
       {
           String sql="insert into tbl_usignup(u_sname,u_semail,u_saddress,u_contactno,u_password,u_cpassword) values('"+fullname+"','"+email+"', '"+address+"','"+contact+"','"+password+"','"+cpassword+"')";
           String result=(db.Query(sql, "User Signup Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='usersignup.jsp';");
            out.println("</script>");
       }
    }

   
}
