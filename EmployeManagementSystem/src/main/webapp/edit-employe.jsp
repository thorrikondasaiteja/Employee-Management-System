<%@ page import="com.model.Employee" %>
<html>
<head><title>Edit Employee</title></head>
<body>
<h2>Edit Employee</h2>
<%
Employee emp = (Employee) request.getAttribute("employee");
%>
<form action="EmployeeServlet?action=update" method="post">
    <input type="hidden" name="id" value="<%= emp.getId() %>">
    Name: <input type="text" name="name" value="<%= emp.getName() %>" required><br><br>
    Email: <input type="email" name="email" value="<%= emp.getEmail() %>"><br><br>
    Salary: <input type="number" step="0.01" name="salary" value="<%= emp.getSalary() %>" required><br><br>
    <input type="submit" value="Update">
</form>
<a href="EmployeeServlet">Cancel</a>
</body>
</html>
