
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <style>

ul {
  list-style-type: none;
  margin: 0;
  padding: 0;
  overflow: hidden;
  background-color: #333;
}

li {
  float: left;
}

li a {
  display: block;
  color: white;
  text-align: center;
  padding: 14px 16px;
  text-decoration: none;
}

li a:hover:not(.active) {
  background-color:white;
  text-decoration: NONE;
  color:black;
}

.active {
  background-color: #04AA6D;
}
</style>
       
       
    </head>
    <body><ul>
  <li><a href="addcategory.jsp">Category</a></li>
  <li><a href="addproduct.jsp">Product</a></li>
  <li><a href="list_category.jsp">Listcategory</a></li>
  <li><a href="list_product.jsp">Listproduct</a></li>
  <li><a href="orderlist.jsp">Orderlist</a></li>
  <li><a href="view_dailyreport.jsp">ListDailyreport</a></li>
  <li><a href="view_workersdetails.jsp">ListWorkersdetails</a></li>
  <li><a href="list_feedback.jsp">ListFeedback</a></li>
  
 
  
  <li style="float:right"><a class="active" style="background-color: red" href="index.html">Logout</a></li>
</ul>
       
    </body>
</html>
