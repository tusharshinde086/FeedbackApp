<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html><body>
<h3>Feedback List</h3>
<a href="${pageContext.request.contextPath}/feedback/new">Add New</a>
<table border="1" cellpadding="5">
<tr><th>ID</th><th>Name</th><th>Email</th><th>Message</th></tr>
<c:forEach var="f" items="${list}">
<tr>
  <td>${f.id}</td>
  <td>${f.name}</td>
  <td>${f.email}</td>
  <td>${f.message}</td>
</tr>
</c:forEach>
</table>
</body></html>
