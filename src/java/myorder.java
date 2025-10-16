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
public class myorder extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        PrintWriter out=resp.getWriter();

   String id=req.getParameter("txt_id"); 
    String event=req.getParameter("btn_submit");
   out.println(id);
    out.println(event);
    database db=new database();
       out.println(db.ConnectDB());
    if(event.equals("Cancel Order"))
           {
            String sql="update tbl_order set order_status='order canceled' where o_id='"+id+"'";
           String result=(db.Query(sql, "Order Canceled Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='myorders.jsp';");
            out.println("</script>");
           }
       
           
}
}
