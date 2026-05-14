<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String basePath = request.getContextPath();
    String registrationExecutionPath = basePath + "/register/execute";

    Object messageObj = request.getAttribute("message");
    String message = messageObj == null ? "" : String.valueOf(messageObj);

    Object emptyFieldMessageObj = request.getAttribute("emptyFieldMessage");
    String emptyFieldMessage = emptyFieldMessageObj == null ? "" : String.valueOf(emptyFieldMessageObj);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Registration</title>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/registration.css">
</head>

<body>

<section class="registration-block">

    <div class="registration-card">

        <h2>Registration Form</h2>

        <form method="post" action="register">

            <div class="form-row">
                <div class="form-group">
                    <input
                            type="text"
                            id="username"
                            name="username"
                            class="form-control"
                            placeholder="Username"
                    >

                    <% if (!message.isEmpty()) { %>
                    <p class="error-message"><%=message%></p>
                    <% } %>
                </div>

                <div class="form-group">
                    <input
                            type="password"
                            id="password"
                            name="password"
                            class="form-control"
                            placeholder="Password"
                    >
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <input
                            type="text"
                            id="firstName"
                            name="firstName"
                            class="form-control"
                            placeholder="First Name"
                    >
                </div>

                <div class="form-group">
                    <input
                            type="text"
                            id="lastName"
                            name="surname"
                            class="form-control"
                            placeholder="Last Name"
                    >
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <input
                            type="email"
                            id="emailAddress"
                            name="email"
                            class="form-control"
                            placeholder="Email"
                    >
                </div>

                <div class="form-group">
                    <input
                            type="tel"
                            id="phoneNumber"
                            name="contact"
                            class="form-control"
                            placeholder="Phone Number"
                    >
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="town">Choose town</label>

                    <select id="town" name="town" class="form-control" required>
                        <c:forEach items="${towns}" var="town">
                            <option value="${town}">
                                    ${town}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <% if (!emptyFieldMessage.isEmpty()) { %>
            <p class="form-error"><%=emptyFieldMessage%></p>
            <% } %>

            <button type="submit" class="btn-primary">
                Register
            </button>

            <div class="login-link">
                <p>Back to login? <a href="login">Login</a></p>
            </div>

        </form>

    </div>

</section>

</body>
</html>