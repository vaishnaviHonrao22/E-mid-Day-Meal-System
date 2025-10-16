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
public class Dailyreport extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      PrintWriter out=resp.getWriter();
        
       String sname=req.getParameter("txt_name"); 
       String address=req.getParameter("txt_address");
        String standard=req.getParameter("txt_std");
       String date=req.getParameter("txt_date");
       String tgirls=req.getParameter("txt_tgirls");
       String tboys=req.getParameter("txt_tboys");
       String agirls=req.getParameter("txt_agirls");
       String aboys=req.getParameter("txt_aboys");
       String pgirls=req.getParameter("txt_pgirls");
       String pboys=req.getParameter("txt_pboys"); 
       String tstudent=req.getParameter("txt_tstudent");
       String todaymeal=req.getParameter("txt_tmeal"); 
       String meal=req.getParameter("txt_meal"); 
        String event=req.getParameter("btn_submit");
        String id=req.getParameter("txt_id");
      
       out.println(sname);
       out.println(address);
       out.println(standard);
       out.println(date);
       out.println(tgirls);
       out.println(tboys);
       out.println(agirls);
       out.println(aboys);
       out.println(pgirls);
       out.println(pboys);
       out.println(tstudent);
        out.println(todaymeal);
        out.println(meal);
        out.println(event);
        out.println(id);
         database db=new database();
           out.println(db.ConnectDB());
           if(event.equals("SUBMIT"))
       {
           String sql="insert into tbl_dailyreport(d_sname,d_saddress,d_date,d_totalgirls,d_totalboys,d_agirls,d_aboys,d_pgirls,d_pboys,d_tstudent,d_totalmeal,d_testingreport,d_standard) values('"+sname+"','"+address+"', '"+date+"','"+tgirls+"','"+tboys+"','"+agirls+"','"+aboys+"','"+pgirls+"','"+pboys+"','"+tstudent+"','sheet/"+todaymeal+"','"+meal+"','"+standard+"')";
           String result=(db.Query(sql, "Report Send Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='dailyreport.jsp';");
            out.println("</script>");
       }
             
                if(event.equals("UPDATE"))
           {
            String sql="update tbl_dailyreport set d_sname='"+sname+"',d_saddress='"+address+"',d_date='"+date+"',d_totalgirls='"+tgirls+"',d_totalboys='"+tboys+"',d_agirls='"+agirls+"',d_aboys='"+aboys+"',d_pgirls='"+pgirls+"',d_pboys='"+pboys+"',d_tstudent='"+tstudent+"',d_totalmeal='"+todaymeal+"',d_testingreport='"+meal+"'where d_id='"+id+"'";
           String result=(db.Query(sql, "Report Updated Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='view_workersdetails.jsp';");
            out.println("</script>");
           }
       
            if(event.equals("DELETE"))
       {
           String sql="delete from tbl_dailyreport where d_id='"+id+"'";
           String result=(db.Query(sql, "Report Deleted Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='view_dailyreport.jsp';");
            out.println("</script>");
       }
             if(event.equals("UPDATE"))
       {
           String sql="update tbl_dailyreport set d_sname='"+sname+"',d_saddress='"+address+"',d_date='"+date+"',d_totalgirls='"+tgirls+"',d_totalboys='"+tboys+"',d_agirls='"+agirls+"',d_aboys='"+aboys+"',d_pgirls='"+pgirls+"',d_pboys='"+pboys+"',d_tstudent='"+tstudent+"',d_totalmeal='"+todaymeal+"',d_testingreport='"+meal +"' where d_id='"+id+"'";
           String result=(db.Query(sql, "Report Deleted Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='view_dailyreport.jsp';");
            out.println("</script>");
       }

    }

  
}
