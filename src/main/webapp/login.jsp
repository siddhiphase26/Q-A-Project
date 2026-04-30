<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login | Q & A System</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .login-box {
            background: white;
            width: 350px;
            padding: 25px;
            border-radius: 5px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
        }

        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #3498db;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }

        button:hover {
            background: #2980b9;
        }

        .error {
            color: red;
            text-align: center;
            margin-bottom: 10px;
        }
    </style>
</head>

<body>

<div class="login-box">

    <h2>User Login</h2>

    <div class="error" id="errorMsg"></div>

      <%
            String code = request.getParameter("code");
            if ("error".equals(code)) {
        %>
            <div class="error">Invalid Username or Password!</div>
        <%
            }
            if ("success".equals(code)) {
        %>
            <div style="color:green; text-align:center; margin-bottom:10px;">Login Successful!</div>
        <%
            }
        %>

    <!-- Form starts here -->
    <form  action="login" method="post">
        <label>Username</label>
        <input type="text" name="uname" id="username" placeholder="Enter username">

        <label>Password</label>
        <input type="password" name="pass" id="password" placeholder="Enter password">

        <button type="submit">Login</button>
    </form>

</div>

<script>
    // Client-side validation before sending to servlet
    function validateForm() {
        let username = document.getElementById("username").value.trim();
        let password = document.getElementById("password").value.trim();
        let errorMsg = document.getElementById("errorMsg");

        if (username === "") {
            errorMsg.innerHTML = "Username is required.";
            return false; // prevent form submission
        }

        if (password === "") {
            errorMsg.innerHTML = "Password is required.";
            return false; // prevent form submission
        }

        // Clear error
        errorMsg.innerHTML = "";
        return true; // submit form to servlet
    }
</script>

</body>
</html>
