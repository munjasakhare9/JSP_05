<%@ page import="java.util.List"%>
<%@ page import="com.demo.model.Student"%>
<%@ page import="com.demo.dao.StudentDao"%>

<html>
<body>
	<h2>index.jsp</h2>

	<h1 align="center" style="color: green">Student Info</h1>
	<div align="center">
		<form action="req1" method="post" enctype="multipart/form-data">
			<table>
				<tr>
					<td align="right">ID:</td>
					<td><input type="text" name="id" value="0" /></td>
				</tr>

				<tr>
					<td align="right">Name:</td>
					<td><input type="text" name="name" /></td>
				</tr>

				<tr>
					<td align="right">City:</td>
					<td><input type="text" name="city" /></td>
				</tr>

				<tr>
					<td align="right">Percentage:</td>
					<td><input type="text" name="percentage" value="0.0" /></td>
				</tr>
				<tr>
					<td align="right">Upload Image:</td>
					<td><input type="file" name="image"></input></td>
				</tr>

				<!-- <tr>
					<td align="right">Upload Resume:</td>
					<td><input type="file" name="docs"></input></td>
				</tr> -->
				<tr>
					<td colspan="2" align="center"><input type="submit" name="b1"
						value="Add" /> <input type="submit" name="b1" value="Delete" />
						<input type="submit" name="b1" value="Display" /></td>
				</tr>
			</table>
		</form>

		<%
		String msg = (String) request.getAttribute("msg");
		%>
		<font color="red" size="5px"> <%
 if (msg != null) {
 	out.println(msg);
 }
 %>
		</font>
	</div>

	<hr color="red">


	<h3 align="center">List of Students</h3>
	<div align="center">
		<table border="1">
			<thead>
				<tr>
					<th>Id</th>
					<th>Name</th>
					<th>City</th>
					<th>Percentage</th>
					<th>Action</th>
				</tr>
			</thead>
			<tbody>
				<%
				List<Student> list = new StudentDao().findAllStudent();
				if (list != null) {
					for (Student s : list) {
				%>
				<tr>
					<td><%=s.getId()%></td>
					<td><%=s.getName()%></td>
					<td><%=s.getCity()%></td>
					<td align="right"><%=s.getPercentage()%></td>
					<td><a href="req1?b1=delete&id=<%=s.getId()%>">Delete</a>

						&nbsp; &nbsp; <a href="req1?b1=display&id=<%=s.getId()%>">View</a></td>
				</tr>
				<%
				}
				}
				%>
			</tbody>
		</table>
	</div>


</body>
</html>
