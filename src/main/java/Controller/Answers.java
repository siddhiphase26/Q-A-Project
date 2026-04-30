package Controller;

import Dto.answer_dto;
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

@WebServlet("/answer")
public class Answers extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        QA_Model model=new QA_Model();
        answer_dto dto=new answer_dto();
        int queId = Integer.parseInt(req.getParameter("que_id"));
        dto.setQue_id(queId);
        int uid=Integer.parseInt(req.getParameter("answered_by"));
        dto.setAnswerd_by(uid);
        dto.setAns_text(req.getParameter("answer"));
       Boolean result=model.answer(dto);

        if (result) {
            resp.sendRedirect("my_que.jsp?code=success");
        } else {
            resp.sendRedirect("answer.jsp?code=error");
        }
    }

}

