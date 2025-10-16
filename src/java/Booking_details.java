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
public class Booking_details extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        PrintWriter out=resp.getWriter();
        HttpSession session=req.getSession();
        String billno=req.getParameter("txt_billno");  
       String schoolname=req.getParameter("txt_sname");  
       String date=req.getParameter("txt_date");  
       
        String event=req.getParameter("btn_submit");
        out.println(billno);
        out.println(schoolname);
        out.println(date);
        
        
        session.setAttribute("bno", billno);
        session.setAttribute("school_name", schoolname);
        session.setAttribute("date", date);
        
        resp.sendRedirect("booking.jsp");
        
    }
    
}
