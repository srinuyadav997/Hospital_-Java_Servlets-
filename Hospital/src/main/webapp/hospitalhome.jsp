<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>home hospital</title>
<style>
#h {
	width: 100%;
	margin: 0%;
	height: 40px;
	border: solid rgb(0, 0, 0) 1px;
	background-color: aqua;
	text-align: center;
	text-decoration: dotted;
	padding-bottom: 20px;
	text-transform: uppercase;
	text-shadow: 1px;
}

#hs {
	width: 100%;
	margin: 0%;
	height: 45px;
	border: solid rgb(8, 8, 8) 1px;
	background-color: rgb(0, 0, 0);
}

#c {
	float: left;
	margin: 1px;
	color: white;
	background-color: black;
	width: 10%;
	height: 40px;
	text-align: center;
}

#u {
	float: left;
	margin: 1px;
	color: white;
	background-color: black;
	width: 10%;
	height: 40px;
	text-align: center;
}

#d {
	float: left;
	margin: 1px;
	color: white;
	background-color: black;
	width: 10%;
	height: 40px;
	text-align: center;
}

#l {
	float: right;
}

#a {
	text-decoration: none;
	color: azure;
}

#te {
	text-align: center;
	color: rgb(246, 8, 8);
	padding-bottom: 40px;
}

h4:hover {
	color: hotpink;
}

body {
	margin: 0%;
	padding: 0%;
	background: url(hospital.png);
	background-attachment: fixed;
	background-size: cover;
}
</style>
</head>
<body>
	<%-- <% if(session.getAttribute("username")==null)
{
	response.sendRedirect("login.jsp");
	
	}
%> --%>

	<div id="h">
		<h1 id="te">HOSPITAL</h1>
	</div>

	<div id="hs">
		<div id="c">
			<a href="http://localhost:8080/Hospital/hospitalhome.jsp" id="a">
				<h4 id="m">Create</h4>
			</a>
		</div>
		<div id="u">
			<a href="http://localhost:8080/Hospital/updatehospital.jsp" id="a">
				<h4 id="m">Update</h4>
			</a>
		</div>

		<div id="d">
			<a href="http://localhost:8080/Hospital/deletehospital.jsp" id="a">
				<h4 id="m">Delete</h4>
			</a>
		</div>
		<div id="d">
			<a href="http://localhost:8080/Hospital/edithospital.jsp" id="a">
				<h4 id="m">Edit</h4>
			</a>
		</div>
		<div id="d">
			<a href="getalldetails" id="a">
				<h4 id="m">GetAll Details</h4>
			</a>
		</div>
		

	</div>

</body>
</html>