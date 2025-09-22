<%@page import="dto.Hospital"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>home page</title>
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

#H {
	float: right;
	margin: 1px;
	color: white;
	background-color: black;
	width: 10%;
	height: 40px;
	text-align: center;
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
	<%
	if (session.getAttribute("username") == null) {
		response.sendRedirect("login.jsp");

	}
	%>

	<div id="h">
		<h1 id="te">HOSPITAL</h1>
	</div>

	<div id="hs">
		<div id="H">
			<a href="http://localhost:8080/Hospital/hospitalhome.jsp" id="a">
				<h4 id="m">Home</h4>
			</a>
		</div>
	</div>
	<%
	List<Hospital> hosp = (List<Hospital>) request.getAttribute("hospitals");
	%>
	<table border="5px">
		<tr>
			<th>Id</th>
			<th>Name</th>
			<th>Website</th>
			<th>Phone</th>
		</tr>

		<%
		for (Hospital hospital : hosp) {
		%>
		<tr>


			<td><%=hospital.getId()%></td>
			<td><%=hospital.getName()%></td>
			<td><%=hospital.getWebsite()%></td>
			<td><%=hospital.getPhone()%></td>
		</tr>

		<%
		}
		%>
	
</body>
</html>