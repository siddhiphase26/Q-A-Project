package Controller;

import Dto.ask_que_dto;
import Dto.login_dto;
import Service.QA_Model;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/my-que")
public class My_Que extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        QA_Model model=new QA_Model();

        ask_que_dto dto=new ask_que_dto();
//        List<ask_que_dto> my_que=model.my_Que();
        HttpSession session = req.getSession(false);

        login_dto login_dto=(login_dto) session.getAttribute("userinfo");
        if (session == null || session.getAttribute("userinfo") == null) {
            resp.sendRedirect("login.jsp");
            return;

        }
        int user_id=login_dto.getUser_id();
        List<ask_que_dto> my_que=model.my_Que(user_id);

        session.setAttribute("my_que",my_que);
        resp.sendRedirect("my_que.jsp");


    }
}
