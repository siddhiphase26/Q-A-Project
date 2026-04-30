package Controller;

import Service.QA_Model;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class Delete_Que extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        QA_Model model = new QA_Model();
        int que_id = Integer.parseInt(req.getParameter("que_id"));
        boolean result = model.deleteQue( que_id);
        if(result){
            resp.sendRedirect("my_que.jsp?code=success");
        }
        else{
            resp.sendRedirect("my_que.jsp?code=error");

        }
    }
}
