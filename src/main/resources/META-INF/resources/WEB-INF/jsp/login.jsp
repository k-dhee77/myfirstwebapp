<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri ="http://www.springframework.org/tags/form" %>


<html>
    <head>
    <title> Login Page </title>
    </head>
    <body>
        <div class="container">
            <h1>Welcome to the login Page!</h1>

            <pre>${error}</pre>
            <form method="post">
                Name: <input type="text" name="name">
                password: <input type="password" name="password">
                <input type="submit">
            </form>
        </div>
    </body>
</html>
