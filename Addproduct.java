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
public class Addproduct extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      PrintWriter out=resp.getWriter();
      
       String p_name=req.getParameter("txt_productname");
        String image=req.getParameter("txt_image");
         String c_name=req.getParameter("txt_catname");
          String description=req.getParameter("txt_description");
           String event=req.getParameter("btn_submit");
           String id=req.getParameter("txt_id");
           
           out.println(p_name);
           out.println(image);
           out.println(c_name);
           out.println(description);
           
           
           database db=new database();
           out.println(db.ConnectDB());
           
           if(event.equals("ADD"))
       {
           String sql="insert into tbl_addproduct(p_name,p_image,c_name,p_description) values('"+p_name+"','"+image+"', '"+c_name+"','"+description+"')";
          String result=(db.Query(sql, "Product Added Successfully..."));
          out.println(result);
            resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='addproduct.jsp';");
            out.println("</script>");
       }
            if(event.equals("UPDATE"))
       {
           String sql="update tbl_addproduct set p_name='"+p_name+"',p_image='"+image+"',c_name='"+c_name+"',p_description='"+description+"' where p_id='"+id+"'";
           String result=(db.Query(sql, "product Updated Successfully..."));
           out.println(result);
           
           resp.sendRedirect("list_category.jsp");
       }
            if(event.equals("DELETE"))
       {
           String sql="delete from tbl_addproduct  where p_id='"+id+"'";
           String result=(db.Query(sql, "product deleted Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='list_product.jsp';");
            out.println("</script>");
       }
    }
  
}
