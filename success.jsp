<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   
    <%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Success Page</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>

<div class="container mt-5">
    <div class="card shadow">
        <div class="card-header bg-success text-white text-center">
            <h2>Registration Successful</h2>
            <p> ${myheader}</p>
             <p>${mydesc} </p>
        </div>

        <div class="card-body">

            <h4>Name : ${user.name}</h4>
             <h4>Password : ${user.password}</h4>
            <h4>Email : ${user.email}</h4>
            <h4>Address : ${user.address}</h4>

            <hr>

            <div class="text-center">
                <a href="contact" class="btn btn-primary">
                    Back to Contact
                </a>
            </div>

        </div>
    </div>
</div>

</body>
</html>