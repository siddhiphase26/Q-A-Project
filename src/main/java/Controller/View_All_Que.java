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
@WebServlet("/view-all-que")
public class View_All_Que extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        QA_Model model=new QA_Model();
        ask_que_dto dto=new ask_que_dto();
        List<ask_que_dto> list=model.view_all_Que();
        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userinfo") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        session.setAttribute("que_list",list);
        resp.sendRedirect("view_all_que.jsp");


    }
}
