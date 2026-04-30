<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Post Your Answer</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 60%;
            margin: 50px auto;
            background: #ffffff;
            padding: 25px;
            border-radius: 6px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
        }

        textarea {
            width: 100%;
            height: 120px;
            padding: 10px;
            margin-top: 8px;
            resize: none;
            border-radius: 4px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        button {
            margin-top: 15px;
            padding: 10px 25px;
            background: #3498db;
            color: white;
            border: none;
            border-radius: 4px;
            font-size: 15px;
            cursor: pointer;
        }

        button:hover {
            background: #2980b9;
        }

        .back-link {
            display: block;
            margin-top: 15px;
            text-align: center;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>Suggest Your Opinion</h2>

    <!-- Answer Form -->
    <form action="answer" method="post">

            <!-- Question Id (coming from link) -->
            <input type="hidden" name="que_id"
                   value="<%= request.getParameter("que_id") %>">
                    <input type="hidden" name="answered_by"
                                  value="<%= request.getParameter("user_id") %>">
<%
String q = request.getParameter("que_id");
String u = request.getParameter("user_id");

int que_id = (q != null && !q.isEmpty()) ? Integer.parseInt(q) : 0;
int user_id = (u != null && !u.isEmpty()) ? Integer.parseInt(u) : 0;
%>
<label>Your Answer (Question ID: <%= que_id %>)</label>


        <textarea name="answer"
                  placeholder="Write your answer here..."
                  required></textarea>

        <button type="submit">Submit Answer</button>
    </form>

    <a class="back-link" href="my_que.jsp">← Back to Questions</a>
</div>

</body>
</html>
