
<

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title></title>
        <link rel="stylesheet" href="bootstrap.css">
        <script src="validation.js"></script>
        <style type="text/css">
            body{
                background-image: url(images/reg.jpg);
                background-repeat: no-repeat;
                background-size: cover;
            }
            .jumbotron{
                width:50%;
                border: 2px solid white;
                background:transparent;
               margin: auto auto auto auto;
                margin-top:5px;
                  box-shadow: 15px 15px;
                  height:650px;
                     
                
                
               
               
            } input[type="submit"]
              {
                  
                  width:40%;
                  height:40px;
              }
            
            input[type="text"],input[type="password"],input[type="email"]
            {
                 background:transparent;
            }
            lable{
                color: white;
                font:bold;
            }
            
            h1{
                color: white;
            }
           
           
            </style>
    </head>
    <body>
        <form action="Adminsignup" method="POST">
        
        <br>
        <div class="container">
        <div class="jumbotron">
            <h1 style="text-align:center"> Admin Signup</h1>
         
            <b>
            <lable>FullName:</lable>
            <input type="text" class="form-control"onkeypress="javascript:return isString(event)" name="txt_fullname" required>
            
            <lable >Email:</lable>
            <input type="email" class="form-control" name="txt_email" required>
            
            <lable >Address:</lable>
            <input type="text" class="form-control" name="txt_address" required>
            
            <lable >Contact No:</lable>
            <input type="text" class="form-control" pattern="[789][0-9]{9}" onkeypress="javascript:return isNumber(event)"maxlength="10" minlength="10" name="txt_contact" required>
            
            <lable >Password:</lable>
            <input type="password" class="form-control" name="txt_password" required>
           
            <lable >Confirm Password:</lable></b>
            <input type="password" class="form-control" name="txt_cpassword" required="">
           
          
               
          
            <br>
            <div class="row">
                <div class="col-sm-6">
            <input type="submit" name="btn_submit" class="btn btn-success btn-lg btn-block" value="SIGNUP">
                </div>
                  <div class="col-sm-6">
            <input type="submit" name="btn_submit"  class="btn btn-danger btn-lg btn-block"value="CANCEL">
                  </div>
            </div> <br>
               <div class="row">
                   <div class="col-sm-2"> </div>
                   <a href="adminlogin.jsp" style="color: white;">Already have an account? Login Here</a>
               </div>
        </div>
        </div>
        </form>
    </body>
</html>
