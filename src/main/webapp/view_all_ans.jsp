<%@ page import="java.util.List" %>
<%@ page import="Dto.answer_dto" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>View Answers</title>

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
            width: 80%;
            margin: 30px auto;
            background: white;
            padding: 20px;
            border-radius: 5px;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        .answer-box {
            border: 1px solid #ddd;
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 15px;
            background: #fafafa;
        }

        .answer-text {
            font-size: 15px;
            margin-bottom: 10px;
        }

        .answer-meta {
            font-size: 13px;
            color: #777;
            text-align: right;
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
    <h2>All Answers</h2>

    <%
        List<answer_dto> list =
                (List<answer_dto>) session.getAttribute("ans_list");

        if (list == null || list.isEmpty()) {
    %>
        <p style="text-align:center; color:red;">No answers found for this question.</p>
    <%
        } else {
            for (answer_dto ans : list) {
    %>

        <div class="answer-box">
            <div class="answer-text">
                <%= ans.getAns_text() %>
            </div>

            <div class="answer-meta">
                Answered by User ID: <%= ans.getAnswerd_by() %>
            </div>
        </div>

    <%
            }
        }
    %>
</div>

</body>
</html>
