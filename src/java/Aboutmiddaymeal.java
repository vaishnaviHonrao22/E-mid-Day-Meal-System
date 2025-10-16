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
public class Aboutmiddaymeal extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        PrintWriter out=resp.getWriter();
        
        String srno=req.getParameter("txt_sno");  
       String name=req.getParameter("txt_name");  
       String pstandard=req.getParameter("txt_pname");  
        String sstandard=req.getParameter("txt_sname");  
       
        String event=req.getParameter("btn_submit");
        out.println(srno);
        out.println(name);
        out.println(pstandard);
        out.println(sstandard);
        
        database db=new database();
       out.println(db.ConnectDB());
       
       if(event.equals("SUBMIT"))
       {
           String sql="insert into tbl_aboutmiddaymeal(a_no,a_name,a_pstandard,a_sstandard) values('"+srno+"','"+name+"','"+pstandard+"','"+sstandard+"')";
           String result=(db.Query(sql, "Meal Added Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='aboutmiddaymeal1.jsp';");
            out.println("</script>");
       }
       
        
    }
    
}
