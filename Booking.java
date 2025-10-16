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
import javax.servlet.http.HttpSession;

/**
 *
 * @author divya
 */
public class Booking extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out=resp.getWriter();
       
       
            String categoryname=req.getParameter("txt_cname");
             String pname=req.getParameter("txt_productname");
              String quantity=req.getParameter("txt_quantity");
               
                String event=req.getParameter("btn_submit");
               
              HttpSession session=req.getSession();
               out.println(categoryname);
               out.println(pname);
               out.println(quantity);
                database db=new database();
           out.println(db.ConnectDB());
               
               
               if(event.equals("ORDER"))
               {
               String sql="insert into tbl_order(o_billno,o_sname,o_date,o_cname,o_pname,o_quantity,o_contactno,order_status) values('"+session.getAttribute("bno")+"','"+session.getAttribute("school_name")+"', '"+session.getAttribute("date")+"','"+categoryname+"','"+pname+"','"+quantity+"','"+session.getAttribute("contact")+"','Order Cofirmed')";
           out.println(db.Query(sql, "Feedback Successfully..."));
           resp.sendRedirect("booking.jsp");
               
               }
              
    }
    

}
