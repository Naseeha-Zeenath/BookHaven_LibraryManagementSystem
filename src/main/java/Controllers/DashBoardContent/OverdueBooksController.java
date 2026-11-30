package Controllers.DashBoardContent;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.BorrowingHistory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class OverdueBooksController {
    Connection connection = DBConnection.getInstance().getConnection();

    private ObservableList<BorrowingHistory> loadOverdueBookData(String sql, String searchOverdueBook) {

        ObservableList<BorrowingHistory> overDueBookList = FXCollections.observableArrayList();

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            if (searchOverdueBook != null) {

                String searchValue = "%" + searchOverdueBook.trim() + "%";

                preparedStatement.setString(1, searchValue);
                preparedStatement.setString(2, searchValue);
                preparedStatement.setString(3, searchValue);
                preparedStatement.setString(4, searchValue);
                preparedStatement.setString(5, searchValue);
                preparedStatement.setString(6, searchValue);

            }

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                BorrowingHistory borrowingHistory = new BorrowingHistory();

                borrowingHistory.setBorrowingId( resultSet.getString("borrowing_id"));
                borrowingHistory.setMemberName( resultSet.getString("member_name"));
                borrowingHistory.setBookTitle( resultSet.getString("title"));
                borrowingHistory.setIssueDate( resultSet.getString("issue_date"));
                borrowingHistory.setDueDate( resultSet.getString("due_date"));
                borrowingHistory.setDaysOverdue(resultSet.getInt("days_overdue"));
                borrowingHistory.setStatus( resultSet.getString("status"));

                overDueBookList.add(borrowingHistory);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return overDueBookList;

    }

    public ObservableList<BorrowingHistory> allOverdueBookData() {
        return loadOverdueBookData(all(), null);
    }

    private String all() {
        return " SELECT b.borrowing_id,m.name AS member_name,bk.title,b.issue_date,b.due_date,b.status," +
                "DATEDIFF(CURDATE(), b.due_date) AS days_overdue\n" +
                "FROM borrowings b JOIN members m ON b.member_id = m.member_id " +
                "JOIN books bk ON b.book_id = bk.book_id\n" +
                "WHERE b.due_date < CURDATE() AND b.return_date IS NULL ORDER BY b.due_date DESC;";
    }

    public ObservableList<BorrowingHistory> searchOverdueBookData(String searchOverdueBook) {
        return loadOverdueBookData(search(), searchOverdueBook);
    }

    private String search() {
        return "SELECT b.borrowing_id, m.name AS member_name, bk.title, " +
                "b.issue_date, b.due_date, b.status, " +
                "DATEDIFF(CURDATE(), b.due_date) AS days_overdue " +
                "FROM borrowings b " +
                "JOIN members m ON b.member_id = m.member_id " +
                "JOIN books bk ON b.book_id = bk.book_id " +
                "WHERE b.due_date < CURDATE() AND b.return_date IS NULL " +
                "AND (b.borrowing_id LIKE ? " +
                "OR m.name LIKE ? " +
                "OR bk.title LIKE ? " +
                "OR b.issue_date LIKE ? " +
                "OR b.due_date LIKE ? " +
                "OR b.status LIKE ?) " +
                "ORDER BY b.due_date DESC;";
    }

}