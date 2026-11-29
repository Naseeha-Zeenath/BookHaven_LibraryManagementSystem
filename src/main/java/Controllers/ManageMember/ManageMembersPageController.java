package Controllers.ManageMember;

import Controllers.Dashboard.DashboardController;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

public class ManageMembersPageController implements Initializable {

    ManageMemberController manageMemberController = new ManageMemberController();
    DashboardController dashboardController = new DashboardController();

    @FXML
    private Button btnLogOut;

    @FXML
    private Button btnMemberStatus;

    @FXML
    private Button btnMemebersSearch;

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
    private Button btnUpdateMember;

    @FXML
    private TableColumn<Member,String> colAddress;

    @FXML
    private TableColumn<Member,String> colContactNo;

    @FXML
    private TableColumn<Member, String> colEmail;

    @FXML
    private TableColumn<Member,String> colId;

    @FXML
    private TableColumn<Member,String> colName;

    @FXML
    private TableColumn<Member,String> colStatus;

    @FXML
    private TableView<Member> tblManageMember;
    @FXML
    private Label txtInvalidUpdateMember;

    @FXML
    private TextField txtManageMember_MembersSearchBar;

    @FXML
    private Label txtManageMember_TotalMemberCount;

    @FXML
    private TextField txtMemberId;

    @FXML
    private TextArea txtUpdateAddress;

    @FXML
    private TextField txtUpdateContactNumber;

    @FXML
    private TextField txtUpdateEmail;

    @FXML
    private TextField txtUpdateFullName;

    private ObservableList<Member> masterMemberList = FXCollections.observableArrayList();

    private Member member;

    @FXML
    void btnLogOutOnAction(ActionEvent event) {
//TODO
    }

    @FXML
    void btnMemberStatusOnAction(ActionEvent event) {
        if (txtMemberId.getText() == null || txtMemberId.getText().isBlank()) {
            txtInvalidUpdateMember.setText("Please select a member...");
        }else {
            member = new Member();
            member.setId(txtMemberId.getText());
            manageMemberController.updateMemberStatus(member);
            txtInvalidUpdateMember.setText(btnMemberStatus.getText()+" Sucessfully");
        }
    }

    @FXML
    void btnUpdateMemberOnAction(ActionEvent event) {

        if (txtMemberId == null || txtMemberId.getText().isBlank()) {
            txtInvalidUpdateMember.setText( "Member not selected...");
        }else if(txtUpdateFullName.getText().isEmpty() || txtUpdateContactNumber.getText().isEmpty() ||
                txtUpdateEmail.getText().isEmpty() || txtUpdateAddress.getText().isEmpty()){
            txtInvalidUpdateMember.setText( "Please fill in all required fields...");
        } else if (txtUpdateContactNumber.getLength() >100) {
            txtInvalidUpdateMember.setText( "Member Name cannot exceed 100 characters...");
        } else if (!txtUpdateContactNumber.getText().matches("^07[0-9]{8}$")) {
            txtInvalidUpdateMember.setText( "Please enter a valid 10-digit mobile number.");
        } else if (!txtUpdateEmail.getText().matches(".+@.+\\..+")) {
            txtInvalidUpdateMember.setText( "Please enter a valid email address.");
        }else {
            member = new Member();
            member.setId(txtMemberId.getText());
            member.setName(txtUpdateFullName.getText());
            member.setContactNo(txtUpdateContactNumber.getText());
            member.setEmail(txtUpdateEmail.getText());
            member.setAddress(txtUpdateAddress.getText());

            txtInvalidUpdateMember.setText(
                    manageMemberController.updateMemberDetails(member)
            );
        }

    }

    @FXML
    void btnMemebersSearchOnAction(ActionEvent event) {
        masterMemberList =manageMemberController.loadSearchMemberData(txtManageMember_MembersSearchBar.getText());
        setMemberData();

        tblManageMember.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, Value) -> {
            txtInvalidUpdateMember.setText(null);
            if (Value != null) {
                txtMemberId.setText(Value.getId());
                txtUpdateFullName.setText(Value.getName());
                txtUpdateContactNumber.setText(Value.getContactNo());
                txtUpdateEmail.setText(Value.getEmail());
                txtUpdateAddress.setText(Value.getAddress());

                if (Value.getStatus().equals("Active")) {
                    btnMemberStatus.setText("Inactive");
                } else {
                    btnMemberStatus.setText("Active");
                }
            }
        });

    }

    private void setMemberData() {
        colId.setCellValueFactory(cell-> new SimpleStringProperty(cell.getValue().getId()));
        colName.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getName()));
        colEmail.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getEmail()));
        colContactNo.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getContactNo()));
        colAddress.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getAddress()));
        colStatus.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getStatus()));

        tblManageMember.setItems(masterMemberList);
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


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtManageMember_TotalMemberCount.setText(dashboardController.memberCount());
    }
}
