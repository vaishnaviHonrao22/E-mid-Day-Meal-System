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
public class Workersdetails extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       PrintWriter out=resp.getWriter();
     
     String name=req.getParameter("txt_name"); 
     String address=req.getParameter("txt_address"); 
     String wname=req.getParameter("txt_name"); 
     String email=req.getParameter("txt_email"); 
     String contact=req.getParameter("txt_contactno"); 
     String aadhar=req.getParameter("txt_aadharno"); 
     String bank=req.getParameter("txt_bank"); 
      String id=req.getParameter("txt_id");
     String event=req.getParameter("btn_submit");
     
     out.println(name);
     out.println(address);
     out.println(wname);
     out.println(email);
     out.println(contact);
     out.println(aadhar);
     out.println(bank);
      database db=new database();
           out.println(db.ConnectDB());
           if(event.equals("SUBMIT"))
       {
           String sql="insert into tbl_workersreport(w_sname,w_saddress,w_workername,w_email,w_contactno,w_aadharno,w_accountno) values('"+name+"','"+address+"', '"+wname+"','"+email+"','"+contact+"','"+aadhar+"','"+bank+"')";
           String result=(db.Query(sql, "Report Send Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='workersdetails.jsp';");
            out.println("</script>");
       }
           if(event.equals("UPDATE"))
           {
            String sql="update tbl_Workersreport set w_sname='"+name+"',w_saddress='"+address+"',w_workername='"+wname+"',w_email='"+email+"',w_contactno='"+contact+"',w_aadharno='"+aadhar+"',w_accountno='"+bank+"' where W_id='"+id+"'";
           String result=(db.Query(sql, "Report Updated Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='view_workersdetails.jsp';");
            out.println("</script>");
           }
            if(event.equals("DELETE"))
           {
            String sql="delete from tbl_Workersreport  where W_id='"+id+"'";
           String result=(db.Query(sql, "Report Deleted Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='view_workersdetails.jsp';");
            out.println("</script>");
           }
    }

    
}
