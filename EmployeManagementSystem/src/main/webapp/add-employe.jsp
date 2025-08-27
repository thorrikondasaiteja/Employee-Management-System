<html>
<head>
    <title>Add Employee</title>
</head>
<body>
    <h2>Add New Employee</h2>
    <form action="EmployeeServlet?action=insert" method="post">
        <p>Name: <input type="text" name="name" required></p>
        <p>Email: <input type="email" name="email"></p>
        <p>Salary: <input type="number" step="0.01" name="salary"></p>
        <input type="submit" value="Save">
        <a href="EmployeeServlet">Cancel</a>
    </form>
</body>
</html>
