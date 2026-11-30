package Controllers.DashBoardContent;


import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewMembersController {
    Connection connection = DBConnection.getInstance().getConnection();

    private ObservableList<Member> loadMemberData(String sql, String searchMember){
        ObservableList<Member> masterMemberList = FXCollections.observableArrayList();

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            if (searchMember != null) {

                String searchValue = "%" + searchMember.trim() + "%";

                preparedStatement.setString(1, searchValue);
                preparedStatement.setString(2, searchValue);
                preparedStatement.setString(3, searchValue);
                preparedStatement.setString(4, searchValue);
                preparedStatement.setString(5, searchValue);

            }
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Member member  = new Member();

                member.setId(resultSet.getString("member_id"));
                member.setName(resultSet.getString("name"));
                member.setEmail(resultSet.getString("email"));
                member.setContactNo( resultSet.getString("phone"));
                member.setAddress( resultSet.getString("address"));
                member.setStatus(resultSet.getString("status"));

                masterMemberList.add(member);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return  masterMemberList;

    }

    public ObservableList<Member> searchMemberdata(String searchMember) {
        return loadMemberData(search(), searchMember);
    }

    public ObservableList<Member> allloadMemberData(){
        return loadMemberData(all(), null);
    }

    private  String all() {
        return "SELECT * FROM members;";
    }

    private  String search() {
        return "SELECT * FROM members WHERE member_id LIKE ? " +
                "OR name LIKE ? " +
                "OR email LIKE ? " +
                "OR phone LIKE ? " +
                "OR address LIKE ?;";
    }
}