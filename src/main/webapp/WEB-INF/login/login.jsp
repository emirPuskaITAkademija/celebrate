<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    Object errorMessage = request.getAttribute("errorMessage");
    String message = errorMessage == null ? "" : (String) errorMessage;
%>

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>

    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="ISO-8859-1">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/login.css">
</head>

<body>

<section class="login-block">

    <div class="container">

        <div class="row">

            <!-- LEFT SIDE -->
            <div class="login-sec">

                <h2>Login Now</h2>

                <form action="authenticate" method="post" class="login-form">

                    <div class="form-group">
                        <label for="username">Username</label>

                        <input
                                id="username"
                                name="username"
                                type="text"
                                class="form-control"
                                placeholder="Enter username"
                                required
                        >
                    </div>

                    <div class="form-group">
                        <label for="password">Password</label>

                        <input
                                id="password"
                                name="password"
                                type="password"
                                class="form-control"
                                placeholder="Enter password"
                                required
                        >
                    </div>

                    <div class="button-wrapper">
                        <button type="submit" class="btn btn-info">
                            Login
                        </button>
                    </div>

                    <a href="registration" class="btn-link">
                        You want to become member?
                    </a>

                </form>

                <% if (!message.isEmpty()) { %>
                <p class="error-message">
                    <%= message %>
                </p>
                <% } %>

            </div>

            <!-- RIGHT SIDE -->
            <div class="banner-sec">

                <div class="banner-overlay">
                    <h1>Celebrate</h1>

                    <p>
                        Create unforgettable birthday memories with friends and family.
                    </p>
                </div>

            </div>

        </div>

    </div>

</section>

</body>
</html>