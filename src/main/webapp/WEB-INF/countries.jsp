<%@ page import="com.academy.celebrate.application.ejb.country.Country" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    List<Country> countries = (List<Country>) request.getAttribute("countries");
%>
<html>
<head>
    <title>Title</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            margin: 40px;
        }

        table{
            border-collapse: collapse;
            width: 500px;
        }

        th,td{
            border: 1px solid #ccc;
            padding: 10px
        }

        th{
            background-color: #f4f4f4;
        }
    </style>
</head>
<body>
<table>
    <thead>
       <tr>
           <th>ID</th>
           <th>Name</th>
       </tr>
    </thead>
    <tbody>
         <% for(Country country: countries){%>
               <tr>
                   <td><%=country.getId()%></td>
                   <td><%=country.getName()%></td>
               </tr>
        <% } %>
    </tbody>
</table>
</body>
</html>
