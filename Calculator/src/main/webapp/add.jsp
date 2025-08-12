<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Addition</title>
    <link rel="stylesheet" href="field.css">
</head>
<body>
    <div id="main">
        <div id="card">
            <h1>Add</h1>
            <form action="add" method="post">
                <input class="box" type="number" name="num1" placeholder="Enter the 1st number" required> <br><br>
                <input class="box" type="number" name="num2" placeholder="Enter the 2nd number" required> <br><br>

                <!-- ✅ Result appears here -->
                <%
                    Object result = request.getAttribute("result");
                    if (result != null) {
                %>
                    <div style="color:white; margin-bottom: 15px;">The sum is: <%= result %></div>
                <%
                    }
                %>

                <input id="btn" type="submit" value="Add">
                <a href = "index.html">Go To Home</a>
            </form>
        </div>
    </div>
</body>
</html>
