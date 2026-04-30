package Controller;

import Dto.answer_dto;
import Dto.ask_que_dto;
import Service.QA_Model;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
@WebServlet("/view-all-answers")
public class View_All_Ans extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      int id=Integer.parseInt(req.getParameter("que_id"));
        QA_Model model=new QA_Model();
        answer_dto dto=new answer_dto();
        List<answer_dto> list=model.view_all_Ans(id);
        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userinfo") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        session.setAttribute("ans_list",list);
        resp.sendRedirect("view_all_ans.jsp");


    }
    }

