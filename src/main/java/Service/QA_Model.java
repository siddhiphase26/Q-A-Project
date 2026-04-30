package Service;

import Dto.answer_dto;
import Dto.ask_que_dto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QA_Model {

    private static final String Driver = "com.mysql.cj.jdbc.Driver";
    private static final String Url = "jdbc:mysql://localhost:3306/qa_project";
    private static final String UserName = "root";
    private static final String Password = "root";
    Connection con = null;


    public Connection getConnection() {
        try {
            Class.forName(Driver);
            con = DriverManager.getConnection(Url, UserName, Password);
            System.out.println("Connection Established");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }


    public int getIdByUsername(String username) {

        int count= 0;
        String query = "SELECT user_id FROM login WHERE username = ?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                count = rs.getInt("user_id");
            }

            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }


public boolean login(String username,String password){
        String uname=username;
        String pass=password;
boolean result=false;
    String query = "SELECT * FROM login WHERE username=? AND password=?";

    try(Connection con= getConnection()){
        PreparedStatement stmt=con.prepareStatement(query);

        stmt.setString(1, username);
        stmt.setString(2, password);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            result = true;
        }
        rs.close();
        stmt.close();
    }
    catch(SQLException e) {
        e.printStackTrace();
    }catch (Exception e) {
        e.printStackTrace();
    }
    return result;
}
    public boolean ask_Que(int user_id,String que_title, String desc) {

        String sql = "INSERT INTO ask_question (user_id, que_title, que_description) VALUES (?,?,?)";

        try (Connection con = getConnection()){
             PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, user_id);
            ps.setString(2, que_title);
            ps.setString(3, desc);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


ask_que_dto dto=new ask_que_dto();
public List<ask_que_dto> view_all_Que(){
List list=new ArrayList<>();
String query="select * from ask_question;";
    try (Connection con = getConnection()){
         PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs= ps.executeQuery() ;

        while(rs.next()){
            ask_que_dto dto = new ask_que_dto();
            dto.setQue_id(rs.getInt("que_id"));
            dto.setUser_id(rs.getInt("user_id"));
           dto.setQue_title(rs.getString("que_title"));
            dto.setQue_description(rs.getString("que_description"));
            dto.setStatus(rs.getString("status"));
            list.add(dto);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

        return list;
}



    public List<ask_que_dto> my_Que(int id){
        List list=new ArrayList<>();
        String query="select * from ask_question where user_id=?;";
        try (Connection con = getConnection()){
             PreparedStatement ps = con.prepareStatement(query) ;
             ps.setInt(1,id);

            ResultSet rs= ps.executeQuery() ;

            while(rs.next()){
                ask_que_dto dto = new ask_que_dto();
                dto.setQue_id(rs.getInt("que_id"));
                dto.setUser_id(rs.getInt("user_id"));

                dto.setQue_title(rs.getString("que_title"));
                dto.setQue_description(rs.getString("que_description"));
                dto.setStatus(rs.getString("status"));
                list.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public boolean answer(answer_dto dto) {

        String sql = "INSERT INTO answer (que_id, answered_by, ans_text) VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, dto.getQue_id());
            ps.setInt(2, dto.getAnswerd_by());
            ps.setString(3, dto.getAns_text());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<answer_dto> view_all_Ans(int que_id){
        List list=new ArrayList<>();
        String query="select * from answer where que_id=?;";
        try (Connection con = getConnection()){
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,que_id);
            ResultSet rs= ps.executeQuery() ;


            while(rs.next()){
                answer_dto ato = new answer_dto();
                ato.setAnswerd_by(rs.getInt("answered_by"));
                ato.setAns_text(rs.getString("ans_text"));

                list.add(ato);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteQue(int que_id){


        int count= 0;
        String query = "delete from ask_question where que_id = ?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setInt(1, que_id);
            count=stmt.executeUpdate();

            if (count>0) {
                return true;
            }
           return false;
        } catch (SQLException e) {
            e.printStackTrace();
        }





    return true ;
    }


}





