<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Career Prediction Result</title>
</head>
<body>

<h2>Career Prediction Result</h2>

<p><strong>Suggested Career:</strong> <%= request.getAttribute("prediction") %></p>
<p><strong>Additional Interests:</strong> <%= request.getAttribute("interests") %></p>

<br>
<a href="index.html">Go Back</a>

</body>
</html>
