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
@WebServlet("/ask-que")
public class Ask_Que extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userinfo") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        login_dto dto = (login_dto) session.getAttribute("userinfo");
        int user_id = dto.getUser_id();

        String que_title = req.getParameter("title");
        String desc = req.getParameter("description");

        QA_Model model = new QA_Model();
        boolean result = model.ask_Que(user_id, que_title, desc);

        if (result) {
            resp.sendRedirect("home.jsp?code=success");
        } else {
            resp.sendRedirect("home.jsp?code=error");
        }
    }
}
