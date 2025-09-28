<html>
<head><title>Employee Form</title></head>
<body>
<h2>Employee Form</h2>
<form action="${pageContext.request.contextPath}/employees" method="post">
    <input type="hidden" name="id" value="${employee.id}" />
    Name: <input type="text" name="name" value="${employee.name}" /><br/>
    Email: <input type="email" name="email" value="${employee.email}" /><br/>
	
	DOB: <input type="date" name="dobStr"            
		    value="${employee.dob != null ? employee.dob.toString().substring(0,10) : ''}" /><br/>
	
    Department: <input type="text" name="department" value="${employee.department}" /><br/>
    <input type="submit" value="Save"/>
</form>
</body>
</html>