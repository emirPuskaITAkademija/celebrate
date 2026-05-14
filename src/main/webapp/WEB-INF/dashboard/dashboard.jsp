<%@ page import="com.academy.celebrate.application.ejb.user.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          type="text/css"
          href="${pageContext.request.contextPath}/css/dashboard.css">
</head>

<body>

<div class="layout">

    <!-- SIDEBAR -->
    <aside class="sidebar">

        <div class="logo">
            Celebrate
        </div>

        <nav class="menu">
            <a href="#" class="menu-item active">Dashboard</a>
            <a href="#" class="menu-item">Birthdays</a>
            <a href="#" class="menu-item">Friends</a>
            <a href="#" class="menu-item">Profile</a>
            <a href="logout" class="menu-item logout">Logout</a>
        </nav>

    </aside>

    <!-- MAIN -->
    <main class="main-content">

        <div class="topbar">

            <div>
                <h1>Welcome back</h1>
                <p>Manage your birthday events and friends.</p>
            </div>

            <div class="user-card">
                <div class="avatar">
                    <%= user.getName().substring(0, 1).toUpperCase() %>
                </div>

                <div>
                    <div class="username">
                        <%= user.getName() %> <%= user.getSurname() %>
                    </div>

                    <div class="email">
                        <%= user.getEmail() %>
                    </div>
                </div>
            </div>

        </div>

        <div class="cards">

            <div class="card">
                <h3>Total Friends</h3>
                <p>24</p>
            </div>

            <div class="card">
                <h3>Upcoming Birthdays</h3>
                <p>5</p>
            </div>

            <div class="card">
                <h3>Notifications</h3>
                <p>3</p>
            </div>

        </div>

        <div class="content-card">

            <h2>Your Profile</h2>

            <div class="profile-grid">

                <div class="profile-item">
                    <span>Username</span>
                    <strong><%= user.getUsername() %></strong>
                </div>

                <div class="profile-item">
                    <span>Email</span>
                    <strong><%= user.getEmail() %></strong>
                </div>

                <div class="profile-item">
                    <span>Contact</span>
                    <strong><%= user.getContact() %></strong>
                </div>

                <div class="profile-item">
                    <span>Town</span>
                    <strong>
                        <%= user.getTown() != null ? user.getTown().getName() : "-" %>
                    </strong>
                </div>

            </div>

        </div>

    </main>

</div>

</body>
</html>