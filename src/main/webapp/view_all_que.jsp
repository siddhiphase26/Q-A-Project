<%@ page import="java.util.List" %>
<%@ page import="Dto.ask_que_dto" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>View All Questions</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 0;
        }

        .top-bar {
            background: #ffffff;
            padding: 10px 20px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .top-bar a {
            text-decoration: none;
            margin-right: 15px;
            color: #3498db;
            font-weight: bold;
        }

        .container {
            width: 90%;
            margin: 30px auto;
            background: white;
            padding: 20px;
            border-radius: 5px;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #3498db;
            color: white;
        }

        tr:nth-child(even) {
            background: #f9f9f9;
        }

        .status-open {
            color: red;
            font-weight: bold;
        }

        .status-closed {
            color: green;
            font-weight: bold;
        }
    </style>
</head>
<body>

<!-- Top Navigation -->
<div class="top-bar">
    <a href="home.jsp">Home</a>
    <a href="login.jsp">Logout</a>
</div>

<div class="container">
    <h2>All Questions</h2>

    <%
        List<ask_que_dto> list =
                (List<ask_que_dto>) session.getAttribute("que_list");

        if (list == null || list.isEmpty()) {
    %>
        <p style="text-align:center; color:red;">No questions found.</p>
    <%
        } else {
    %>

    <table>
        <tr>
            <th>Question Title</th>
            <th>Description</th>
            <th>Status</th>
        </tr>

        <%
            for (ask_que_dto q : list) {
        %>
        <tr>
                       <td>
                           <a href="view-all-answers?que_id=<%= q.getQue_id() %>">
                               <%= q.getQue_title() %>
                           </a>
                       </td>

            <td><%= q.getQue_description() %></td>
             <td>
              <a href="answer.jsp?que_id=<%= q.getQue_id() %>&user_id=<%= q.getUser_id() %>">Answer</a>
             </td>
        </tr>
        <%
            }
        %>
    </table>

    <%
        }
    %>
</div>

</body>
</html>