<%@ page import="java.util.List" %>
<%@ page import="com.model.Employee" %>
<html>
<head><title>Employee List</title></head>
<body>
  <h2>Employee List</h2>
  <p><a href="EmployeeServlet?action=new">➕ Add New Employee</a></p>

  <table border="1" cellpadding="8">
    <tr>
      <th>ID</th><th>Name</th><th>Email</th><th>Salary</th><th>Actions</th>
    </tr>
    <%
      List<Employee> list = (List<Employee>) request.getAttribute("listEmployees");
      if (list != null && !list.isEmpty()) {
        for (Employee emp : list) {
    %>
    <tr>
      <td><%= emp.getId() %></td>
      <td><%= emp.getName() %></td>
      <td><%= emp.getEmail() %></td>
      <td><%= emp.getSalary() %></td>
      <td>
        <a href="EmployeeServlet?action=edit&id=<%= emp.getId() %>">✏ Edit</a>
        |
        <form action="EmployeeServlet?action=delete" method="post" style="display:inline;">
          <input type="hidden" name="id" value="<%= emp.getId() %>">
          <button type="submit" onclick="return confirm('Delete this employee?')">🗑 Delete</button>
        </form>
      </td>
    </tr>
    <%  } } else { %>
    <tr><td colspan="5">No employees yet. Click “Add New Employee”.</td></tr>
    <% } %>
  </table>
</body>
</html>