package Controllers.DashBoardContent;

import Controllers.Dashboard.DashboardController;
import Controllers.Dashboard.DashboardPageController;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Member;

import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class ViewMembersPageController implements Initializable {

    ViewMembersController viewMembersController = new ViewMembersController();
    DashboardController dashboardController = new DashboardController();

    @FXML
    private Button btnLogOut;

    @FXML
    private Button btnNavAddBook;

    @FXML
    private Button btnNavAddMember;

    @FXML
    private Button btnNavBorrowingHistory;

    @FXML
    private Button btnNavDashboard;

    @FXML
    private Button btnNavIssueBook;

    @FXML
    private Button btnNavManageMembers;

    @FXML
    private Button btnNavReturnBook;


    @FXML
    private Button btnTotalMembers_Search;

    @FXML
    private Label txtTotalMembers_TotalMemberCount;

    @FXML
    private Label txtTotalMembers_ActiveCount;

    @FXML
    private Label txtTotalMembers_InactiveCount;

    @FXML
    private TextField txtTotalMembers_SearchBar;


    @FXML
    private TableColumn<Member,String> colAddress;

    @FXML
    private TableColumn<Member,String> colEmail;

    @FXML
    private TableColumn<Member,String> colMemberId;

    @FXML
    private TableColumn<Member,String> colName;

    @FXML
    private TableColumn<Member,String> colPhone;

    @FXML
    private TableColumn<Member,String> colStatus;

    @FXML
    private TableView<Member> tblMembers;

    private ObservableList<Member> masterMemberList = FXCollections.observableArrayList();

    private void setMemberTable(){
        colMemberId.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getId()));
        colName.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getName()));
        colEmail.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getEmail()));
        colPhone.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getContactNo()));
        colAddress.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getAddress()));
        colStatus.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getStatus()));

        tblMembers.setItems(masterMemberList);

    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }

    @FXML
    void btnNavAddBookOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/AddBook_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void btnNavAddMemberOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/AddMember_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void btnNavBorrowingHistoryOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/BorrowingHistory_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void btnNavDashboardOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Dashboard_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void btnNavIssueBookOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/IssueBook_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void btnNavManageMembersOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/ManageMembers_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void btnNavReturnBookOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/ReturnBook_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }


    @FXML
    void btnTotalMembers_SearchOnAction(ActionEvent event) {
        masterMemberList = viewMembersController.searchMemberdata(txtTotalMembers_SearchBar.getText());
        setMemberTable();
    }




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        masterMemberList = viewMembersController.allloadMemberData();
        setMemberTable();
        txtTotalMembers_TotalMemberCount.setText(dashboardController.memberCount());
        txtTotalMembers_ActiveCount.setText(dashboardController.activeMemberCount());
        txtTotalMembers_InactiveCount.setText(dashboardController.inactiveMemberCount());
    }
}
