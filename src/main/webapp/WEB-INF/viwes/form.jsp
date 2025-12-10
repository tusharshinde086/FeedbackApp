<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html><body>
<h3>Add Feedback</h3>
<form:form modelAttribute="feedback" 
           method="post" 
           action="${pageContext.request.contextPath}/feedback/save">
  <div>Name: <form:input path="name"/></div>
  <div>Email: <form:input path="email"/></div>
  <div>Message: <form:textarea path="message"/></div>
  <input type="submit" value="Submit"/>
</form:form>
</body></html>
