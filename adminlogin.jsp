

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title> </title>
        <link rel="stylesheet" href="bootstrap.css"> 
        <script src="validation.js"></script>
        
         <style type="text/css">
             body{
                 background-image:url(images/b1.jpg);
                 background-repeat: no-repeat;
                 background-size: cover;
             }
             .jumbotron{
                 width:50%;
                 margin: auto auto auto auto;
                 margin-top: 50px;
                 background-color: white;
                 box-shadow: 10px 10px;
                
                
                
                
             }
             h1{
                 padding:5px;
             }
              input[type="submit"]
              {
                  background-image:url(images/b1.jpg);
                    background-repeat: no-repeat;
                 background-size: cover;
                  width:40%;
                  height:40px;
              }
             
             
             </style>
         </head>
             
    
         
         <body>
              <form action="Adminlogin" method="POST">
             <div class="container">
        
        <div class="jumbotron">
            
             <h1 style="text-align:center">Admin Login</h1><hr>
            
            <b><lable >Email:</lable>
            <input type="email" name="txt_email" class="form-control" placeholder="Enter Email"required>
            <hr>
            <lable >Password:</lable>
            <input type="password" name="txt_password"class="form-control" maxlength="6" placeholder="******" required>
            <a href="forgetpassworda.jsp">ForgetPassword?</a>
            <br>
                 
          
               <hr>
            <div class="row">
                <div class="col-sm-1">
                    
                </div>
                <div class="col-sm-10">
            <input type="submit" name="btn_submit"class="btn btn-primary btn-lg btn-block" value="LOGIN"><br>
                </div>
                <div class="col-sm-1">
                </div>
                </div>
                
              <div class="row">
                <div class="col-sm-1">
                    
                </div>
                <div class="col-sm-10">
            <input type="submit" name="btn_submit"class="btn btn-primary btn-lg btn-block" value="CANCEL"><br>
                </div>
                <div class="col-sm-1">
                </div>
                </div>   
               <a href="adminsignup.jsp">Do not have an account? Signup Here</a>
           
                
            </div>
            
          
            
        </div>
       
              </form>
    </body>
   
    
</html>
