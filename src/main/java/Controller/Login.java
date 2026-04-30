package Controller;

import Dto.login_dto;
import Service.QA_Model;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/login")
public class Login extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        QA_Model model = new QA_Model();

        String username = req.getParameter("uname");
        String password = req.getParameter("pass");

        if (model.login(username, password)) {

            int user_id = model.getIdByUsername(username);

            login_dto dto = new login_dto();
            dto.setUser_id(user_id);
            dto.setUsername(username);

            HttpSession session = req.getSession();
            session.setAttribute("userinfo", dto);

            resp.sendRedirect("home.jsp");
        } else {
            resp.sendRedirect("login.jsp?code=error");
        }
    }
}
