

<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.Connection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title></title>
         <link rel="stylesheet" href="bootstrap.css">
         <style type="text/css">
             h2{
                 text-align:center;
                 color: white;
             }
             body{
                 background: #c31432;  /* fallback for old browsers */
background: -webkit-linear-gradient(to right, #240b36, #c31432);  /* Chrome 10-25, Safari 5.1-6 */
background: linear-gradient(to right, #240b36, #c31432); /* W3C, IE 10+/ Edge, Firefox 16+, Chrome 26+, Opera 12+, Safari 7+ */

             }
           
            
         </style>
    </head>
    <body>
        <%@include file="User_Header.jsp" %>
        
        <br>
        <br>
        <div class="container">
            <h2>MIDDAYMEAL RATE DISTRIBUTION</h2>
            <table class="table table-bordered" style="border:2px black">
  <thead>
    <tr >
        <th scope="col" style="color: yellow">SR.NO</th>
      <th scope="col" style="color: yellow">STANDARD</th>
      <th scope="col" style="color: yellow">VEGATABLES</th>
      <th scope="col" style="color: yellow">FUEL</th>
      <th scope="col" style="color: yellow">NUTRITION</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row" style="color: white">1</th>
      <td style="color: white"> 1 to 5</td>
      <td style="color: white">38%</td>
      <td style="color: white">34%</td>
      <td style="color: white">28%</td>
    </tr>
    <tr>
      <th scope="row" style="color: white">2</th>
      <td style="color: white">6 to 8</td>
      <td style="color: white">40%</td>
      <td style="color: white">31%</td>
       <td style="color: white">29%</td>
    </tr>
 
  </tbody>
</table>
        </div>
         <br><br><br>
        <div class="container">
            <h2>CENTER AND STATE RATE</h2>
            <table class="table table-bordered" style="border:2px black">
  <thead>
    <tr>
      <th scope="col" style="color: yellow">SR.NO</th>
      <th scope="col" style="color: yellow">STANDARD</th>
      <th scope="col" style="color: yellow">CENTER</th>
      <th scope="col" style="color: yellow">STATE</th>
      <th scope="col" style="color: yellow">TOTAL</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row" style="color: white">1</th>
      <td style="color: white"> 1 to 5</td>
      <td style="color: white">1.25</td>
      <td style="color: white">0.83</td>
      <td style="color: white">2.08</td>
    </tr>
    <tr>
      <th scope="row" style="color: white">2</th>
      <td style="color: white">6 to 8</td>
      <td style="color: white">1.87</td>
      <td style="color: white">1.24</td>
       <td style="color: white">3.11</td>
    </tr>
   
  </tbody>
</table>
        </div>
         <br><br><br>
        <div class="container">
            <h2>MIDDAYMEAL DISTRIBUTION ACCORDING TO RATE</h2>
            <table class="table table-bordered" style="border:2px black">
  <thead>
    <tr>
      <th scope="col" style="color: yellow">SR.NO</th>
      <th scope="col"style="color: yellow">STANDARD</th>
      <th scope="col" style="color: yellow">VRGATABLES</th>
      <th scope="col" style="color: yellow">FUEL</th>
      <th scope="col" style="color: yellow">NUTRITION</th>
      <th scope="col" style="color: yellow">OIL</th>
      <th scope="col" style="color: yellow">TOTAL</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row" style="color: white">1</th>
      <td style="color: white"> 1 to 5</td>
      <td style="color: white">0.79</td>
      <td style="color: white">0.71</td>
      <td style="color: white">0.58</td>
       <td style="color: white">0</td>
        <td style="color: white">2.08</td>
    </tr>
    <tr>
      <th scope="row" style="color: white">2</th>
      <td style="color: white">6 to 8</td>
      <td style="color: white">1.24</td>
      <td  style="color: white">0.97</td>
       <td style="color: white">0.90</td>
        <td style="color: white">0</td>
         <td style="color: white">3.11</td>
    </tr>
   
  </tbody>
</table>
        </div>
          <br>
        <br>
        <div class="container">
            <h2>WORKERS PAYMENT</h2>
            <table class="table table-bordered" style="border:2px black">
  <thead>
    <tr>
      <th scope="col" style="color: yellow">SR.NO</th>
      <th scope="col" style="color: yellow">CENTER</th>
      <th scope="col" style="color: yellow">STATE</th>
      <th scope="col" style="color: yellow">TOTAL</th>
      
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row" style="color: white">1</th>
      <td style="color: white"> 600</td>
      <td style="color: white">1900</td>
      <td style="color: white">2500</td>
      
    </tr>
   
 
  </tbody>
</table>
        </div>
           <br>
        <br>
        <div class="container">
            <h2>DAILY MENU ITEMS</h2>
            <table class="table table-bordered" style="border:2px black">
  <thead>
    <tr>
      <th scope="col" style="color: yellow">SR.NO</th>
      <th scope="col" style="color: yellow">DAY</th>
      <th scope="col" style="color: yellow">MENU</th>
      <th scope="col" style="color: yellow">NUTRITION</th>
      
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row" style="color: white">1</th>
      <td style="color: white"> MONDAY</td>
      <td style="color: white">GREEN GRAM BEAMS AND RICE</td>
      <td style="color: white">-</td>
      
    </tr>
    <tr>
   <th scope="row" style="color: white">2</th>
      <td style="color: white"> TUESDAY</td>
      <td style="color: white"> CHICK PEAS AND RICE</td>
      <td style="color: white">-</td>
    </tr>
    <tr>
   <th scope="row" style="color: white">3</th>
      <td style="color: white"> WEDNESDAY</td>
      <td style="color: white"> GREEN PEAS AND RICE</td>
      <td style="color: white">-</td>
    </tr>
    <tr>
   <th scope="row" style="color: white">4</th>
      <td style="color: white"> THURSDAY</td>
      <td style="color: white"> CHICK PEAS AND RICE</td>
      <td style="color: white">-</td>
    </tr>
     <tr>
   <th scope="row" style="color: white">5</th>
      <td style="color: white"> FRIDAY</td>
      <td style="color: white"> GREEN PEAS AND RICE</td>
      <td style="color: white">-</td>
    </tr>
        <tr>
   <th scope="row" style="color: white">6</th>
      <td style="color: white">SATURDAY</td>
      <td style="color: white"> GREEN GRAM BEAMS AND RICE</td>
      <td style="color: white">PEANUT JGGREE</td>
    </tr>
  </tbody>
</table>
          
    </body>
</html>
