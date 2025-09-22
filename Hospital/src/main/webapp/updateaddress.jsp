<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Register Address</title>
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

#to {
	margin: 0%;
	padding: 0%;
	background-image: url("hospital.png");
	background-attachment: fixed;
	background-size: cover;
}

#te {
	text-align: center;
	color: rgb(246, 8, 8);
	padding-bottom: 40px;
}

h4:hover {
	color: rgb(192, 16, 16);
}

a:hover {
	color: rgb(192, 16, 16);
}

#r {
	padding: 10%;
}

#rig {
	background-color: rgb(84, 124, 124);
	width: 400px;
	height: 250px;
}
</style>
</head>
<body id="to">
<% if(session.getAttribute("username")==null)
{
	response.sendRedirect("login.jsp");
	
	}
%>>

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
	<div id="r">
		<center>
			<fieldset id="rig">
				<center>
					<h1 style="color: black";>Update Address</h1>
				</center>
				<center>
					<form action="updateaddress" method="post">
						<center></center>
						<table>

							<tr>
								<td style="color: Black";>Id :</td>
								<td><input type="number" placeholder="Enter Id"
									style="color: Black" ;  name="id"></td>
							</tr>
							<tr>
								<td style="color: Black";>Name :</td>
								<td><input type="text" placeholder="Name"
									style="color: Black" ;  name="name"></td>
							</tr>
							<tr>
								<td style="color: Black";>City :</td>
								<td><input type="text" placeholder="Enter city"
									style="color: Black" ; name="city"></td>
							</tr>

							<tr>
								<td style="color: Black";>State :</td>
								<td><input type="text" placeholder="Enter state"
									style="color: Black" ; name="state"></td>
							</tr>
							<tr>
								<td style="color: Black";>Pincode :</td>
								<td><input type="number" placeholder="Enter pincode"
									style="color: Black" ; name="pincode"></td>
							</tr>

						</table>

						<input type="submit" value="submit" style="color: Black"; >
						<input type="reset" value="reset" style="color: Black";> <br>
						<br>
				</center>
	</div>

</body>
</html>