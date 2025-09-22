<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login Page</title>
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
	height: 200px;
}
</style>
</head>
<body id="to">

	<div id="h">
		<h1 id="te">HOSPITAL</h1>
	</div>

	<div id="hs"></div>
	<div id="r">
		<center>
			<fieldset id="rig">
				<center>
					<h1 style="color: black";>Hospital Login</h1>
				</center>
				<center>
					<form action="login" method="post">
						
						<table>

							<tr>
								<td style="color: Black";>Username :</td>
								<td><input type="email" placeholder="Enter Username"
									style="color: Black" ;  name="uname"></td>
							</tr>
							<tr>
								<td style="color: Black";>Password :</td>
								<td><input type="password" placeholder="Enter Password"
									style="color: Black" ; name="Password"></td>
							</tr>
						</table>
						
					
			&nbsp &nbsp &nbsp &nbsp	&nbsp &nbsp	<input type="submit" value="login" style="color: Black"; > &nbsp &nbsp &nbsp
						&nbsp<input type="reset" value="reset" style="color: Black";> 
						
						
				</center>
	</div>

</body>
</html>