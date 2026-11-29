package Controllers.DashBoardContent;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import jdk.jfr.Category;
import model.Author;
import model.Book;
import model.BookCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ViewBookController {
    Connection connection = DBConnection.getInstance().getConnection();

    private ObservableList<Book> loadBookData(String sql, String searchMember){

        ObservableList<Book> masterBookList = FXCollections.observableArrayList();


        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);


            if (searchMember != null) {

                String searchValue = "%" + searchMember.trim() + "%";

                preparedStatement.setString(1, searchValue);
                preparedStatement.setString(2, searchValue);
                preparedStatement.setString(3, searchValue);
                preparedStatement.setString(4, searchValue);
                preparedStatement.setString(5, searchValue);
                preparedStatement.setString(6, searchValue);

            }
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Book book = new Book();

                book.setId(resultSet.getInt("book_id"));
                book.setIsbn( resultSet.getString("isbn"));
                book.setTitle( resultSet.getString("title"));
                book.setAuthorName(resultSet.getString("author_name"));
                book.setCategoryName( resultSet.getString("category_name"));
                book.setYear(Integer.valueOf(resultSet.getString("published_year")));
                book.setQuantity(resultSet.getInt("quantity"));
                book.setAvailableQty( resultSet.getInt("available_quantity"));

                masterBookList.add(book);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return  masterBookList;

    }

    public ObservableList<Book> allBookData() {
        return loadBookData(all(), null);
    }

    private  String all() {
        return  "select b.book_id,b.isbn,title,a.author_name,bc.category_name,\n" +
                " b.published_year,b.quantity,b.available_quantity \n" +
                " FROM books b INNER JOIN authors a ON b.author_id = a.author_id\n" +
                " INNER JOIN book_categories bc ON b.category_id = bc.category_id;\n";
    }

    public ObservableList<Book> searchBookdata(String searchMember) {
        return loadBookData(search(), searchMember);
    }



    private  String search() {
        return "SELECT b.book_id, b.isbn, b.title, a.author_name, " +
                "bc.category_name, b.published_year, b.quantity, " +
                "b.available_quantity " +
                "FROM books b " +
                "INNER JOIN authors a ON b.author_id = a.author_id " +
                "INNER JOIN book_categories bc ON b.category_id = bc.category_id " +
                "WHERE b.book_id LIKE ? " +
                "OR b.isbn LIKE ? " +
                "OR b.title LIKE ? " +
                "OR a.author_name LIKE ? " +
                "OR bc.category_name LIKE ? " +
                "OR b.published_year LIKE ?";
    }
}

