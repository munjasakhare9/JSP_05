<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<%@ page import="com.demo.model.Student"%>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	Student s = (Student) request.getAttribute("student");
	%>

	<h2 align="center">Student Details</h2>
	<div align="center">
		<form action="req1" method="get">
			<table>
				<tr>
					<td align="right">ID:</td>
					<td><input type="text" name="id" value="<%=s.getId()%>"
						readonly="readonly" /></td>
				</tr>

				<tr>
					<td align="right">Name:</td>
					<td><input type="text" name="name" value="<%=s.getName()%>" /></td>
				</tr>

				<tr>
					<td align="right">City:</td>
					<td><input type="text" name="city" value="<%=s.getCity()%>" /></td>
				</tr>

				<tr>
					<td align="right">Percentage:</td>
					<td><input type="text" name="percentage"
						value="<%=s.getPercentage()%>" /></td>
				</tr>

				<tr>
					<td colspan="2" align="center"><a href="index.jsp">Back</a> &nbsp &nbsp<input
						type="submit" name="b1" value="Update" /></td>
				</tr>
			</table>
		</form>
	</div>


	<%
	String msg = (String) request.getAttribute("msg");
	%>

	<font color="red" size="5px"> <%
 if (msg != null) {
 	out.println(msg);
 }
 %>
	</font>
</body>
</html>