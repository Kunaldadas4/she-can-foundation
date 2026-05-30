<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style >
body{

justify-content: center;
align-items:center;
display: flex;
background-Color:aqua; 
height:100vh;
}

.container
{
background-color:white;
width:350px;
padding :30px;
border-radius: 10px;
box-shadow: 4px 4px 10px rgba(0, 0, 0, 0.3);
}

button{
width:100%;
border-radius: 10px;
padding: 10px;
background-color: blue;
color:white;
font-size: 16px;
cursor: pointer;
}

button:hover {
	background-color: darkblue;
}

label
{
display: block;
margin-bottom: 5px;
font-weight: bold;
}

input,textarea {
	width: 100%;
	padding:10px;
	
}
</style>
</head>
<body >

<form action="ContactServlet" method="post">

<div class="container">
<center><h2>Contact Form</h2></center>
<label >Enter Your Name:</label>
<input type="text" name="name" placeholder="Enter your Name"> <br><br>

<label>Email :</label>
<input type="email" placeholder="Enter email" name="email"/><br><br>

<label >message :</label>
<textarea name="message"></textarea><br><br>

<button type="submit" name="button">Submit</button>
</div>
</form>
</body>
</html>