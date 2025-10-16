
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
public class Addcategory extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       PrintWriter out=resp.getWriter();
       
       String cat_name=req.getParameter("txt_categoryname");
       String image=req.getParameter("txt_image");
       String description=req.getParameter("txt_description");
       String event=req.getParameter("btn_submit");
       String id=req.getParameter("txt_id");
       
       out.println(cat_name);
       out.println(image);
       out.println(description);
      
       
       
       database db=new database();
       out.println(db.ConnectDB());
       
       if(event.equals("ADD"))
       {
           String sql="insert into tbl_addcategory(c_name,c_image,c_description) values('"+cat_name+"','"+image+"','"+description+"')";
           String result=(db.Query(sql, "Category Added Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='addcategory.jsp';");
            out.println("</script>");
       }
       
       
       if(event.equals("UPDATE"))
       {
           String sql="update tbl_addcategory set c_name='"+cat_name+"',c_image='"+image+"',c_description='"+description+"' where c_id='"+id+"'";
           String result=(db.Query(sql, "Category Updated Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='list_category.jsp';");
            out.println("</script>");
       }
       
       
         if(event.equals("DELETE"))
       {
           String sql="delete from tbl_addcategory  where c_id='"+id+"'";
           String result=(db.Query(sql, "Category Deleted Successfully..."));
           resp.setContentType("text/html");
            out.println("<script type=\"text/javascript\">");
            out.println("alert('"+result+"');");
            out.println("location='list_category.jsp';");
            out.println("</script>");
       }
       
        
    }

    

}