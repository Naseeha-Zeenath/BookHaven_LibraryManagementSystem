package Controllers.ManageMember;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ManageMemberController {

    Connection connection = DBConnection.getInstance().getConnection();

    public ObservableList<Member> loadSearchMemberData(String searchValue) {

        ObservableList<Member> masterMemberList = FXCollections.observableArrayList();

        String sql = "SELECT * FROM members WHERE member_id LIKE ? " +
                "OR name LIKE ? " +
                "OR email LIKE ? " +
                "OR phone LIKE ? " +
                "OR address LIKE ?;";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            if (searchValue != null) {

                searchValue = "%" + searchValue.trim() + "%";

                preparedStatement.setString(1, searchValue);
                preparedStatement.setString(2, searchValue);
                preparedStatement.setString(3, searchValue);
                preparedStatement.setString(4, searchValue);
                preparedStatement.setString(5, searchValue);

            }
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Member member = new Member();

                member.setId( resultSet.getString("member_id"));
                member.setName( resultSet.getString("name"));
                member.setEmail( resultSet.getString("email"));
                member.setContactNo(resultSet.getString("phone"));
                member.setAddress(resultSet.getString("address"));
                member.setStatus( resultSet.getString("status"));

                masterMemberList.add(member);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return  masterMemberList;

    }


    public void updateMemberStatus(Member member) {
        if(member.getId() != null){
              String SearchSql = "SELECT status FROM members WHERE member_id = '"+member.getId()+"';";
              String UpdateSql = "UPDATE members SET status = ? WHERE member_id = '"+member.getId()+"';";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(SearchSql);
                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {

                    String status = resultSet.getString("status");

                    if (status.equals("Active")) {
                        status = "Inactive";
                    } else {
                        status = "Active";
                    }

                    preparedStatement = connection.prepareStatement(UpdateSql);
                    preparedStatement.setString(1, status);
                    preparedStatement.executeUpdate();
                }


            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public String updateMemberDetails(Member member) {


            String sql = "UPDATE members SET name = ?,phone = ?,email = ?,address = ? WHERE member_id = ?";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, member.getName());
                preparedStatement.setString(2, member.getContactNo());
                preparedStatement.setString(3, member.getEmail());
                preparedStatement.setString(4, member.getAddress());
                preparedStatement.setString(5, member.getId());

                preparedStatement.executeUpdate();



            } catch (SQLException e) {
                throw new RuntimeException(e);
            }


        return "Successfully Updated!";
    }
}
