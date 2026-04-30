<%@ page import="Service.QA_Model" %>
<%@ page import="Dto.login_dto" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Ask a Question | Q&A System</title>
    <style>
        body {
            font-family: Arial;
            background: #f4f6f8;
            margin: 0;
            padding: 0;
        }

        /* Top bar */
        .top-bar {
            background: #ffffff;
            padding: 10px 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .top-bar a {
            text-decoration: none;
            padding: 8px 14px;
            border-radius: 4px;
            color: white;
            font-size: 14px;
        }

        .home-btn {
            background: #3498db;
        }

        .logout-btn {
            background: #e74c3c;
        }

        .container {
            width: 500px;
            margin: 40px auto;
            background: white;
            padding: 20px;
            border-radius: 5px;
            text-align: left;
        }

        h2 {
            text-align: center;
        }

        input[type="text"], textarea {
            width: 100%;
            padding: 8px;
            margin: 5px 0 15px 0;
            border-radius: 4px;
            border: 1px solid #ccc;
        }

        textarea {
            height: 100px;
        }

        button {
            padding: 10px 20px;
            background: #3498db;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            width: 100%;
        }

        button:hover {
            background: #2980b9;
        }

        /* Links */
        .links {
            margin-top: 20px;
        }

        .links a {
            margin: 0 15px;
            text-decoration: none;
            color: #3498db;
            font-weight: bold;
        }

        .links a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<!-- Top Navigation -->
<div class="top-bar">
    <a href="home.jsp" class="home-btn">Home</a>
    <a href="login.jsp" class="logout-btn">Logout</a>
</div>

<!-- Ask Question Form -->
<div class="container">
    <h2>Ask a Question</h2>

    <form action="ask-que" method="post">

        <label>Question Title:</label>
    <%
        login_dto dto = (login_dto) session.getAttribute("userinfo");
        if (dto == null) {
            response.sendRedirect("login.jsp");
            return;
        }
    %>
         <input type="text" name="title" placeholder="Enter question title" required>

        <label>Problem Description:</label>
        <textarea name="description" placeholder="Describe your problem" required></textarea>

        <button type="submit">Ask ?</button>
    </form>
    <%
                String code = request.getParameter("code");
                if ("error".equals(code)) {
            %>
                <div style="color:red; text-align:center; margin-bottom:10px;">Retry Again....</div>
            <%
                }
                if ("success".equals(code)) {
            %>
                <div style="color:green; text-align:center; margin-bottom:10px;">Will you want to ask more Question?</div>
            <%
                }
            %>

    <!-- Hyperlinks -->
    <div class="links">
        <a href="view-all-que">View All Questions</a>
        <a href="my-que">My Questions</a>
    </div>
</div>

</body>
</html>
