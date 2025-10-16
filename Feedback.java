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
public class Feedback extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    PrintWriter out=resp.getWriter();
     
    String schoolname=req.getParameter("txt_schoolname");
    String address=req.getParameter("txt_schooladdress"); 
  String grade=req.getParameter("txt_grade");
  String event=req.getParameter("btn_submit");
  
   out.println(schoolname);
    out.println(address);
    out.println(grade);
     database db=new database();
           out.println(db.ConnectDB());
           if(event.equals("SUBMIT"))
       {
           String sql="insert into tbl_feedback(f_s_name,f_s_address,f_grade) values('"+schoolname+"','"+address+"', '"+grade+"')";
          String result=(db.Query(sql, "Feedback  Send Successfully..."));
            resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='feedback.jsp';");
            out.println("</script>");
       }
  
    }

   
}
