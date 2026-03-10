package view;


import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class UserPage {

 private Stage stage;
 private TextField usernameField;
 private PasswordField passwordField;

 public UserPage(Stage stage) {
     this.stage = stage;

     // Create layout
     GridPane grid = new GridPane();
     grid.setPadding(new Insets(20));
     grid.setHgap(10);
     grid.setVgap(10);

     // Username
     Label userLabel = new Label("Username:");
     usernameField = new TextField();
     grid.add(userLabel, 0, 0);
     grid.add(usernameField, 1, 0);

     // Password
     Label passLabel = new Label("Password:");
     passwordField = new PasswordField();
     grid.add(passLabel, 0, 1);
     grid.add(passwordField, 1, 1);

     // Buttons
     Button createBtn = new Button("Create");
     Button readBtn = new Button("Read");
     Button updateBtn = new Button("Update");
     Button deleteBtn = new Button("Delete");
     Button testBtn = new Button("Test");

     // Button actions (placeholder logic)
     
     
     createBtn.setOnAction(e -> {
         System.out.println("Create button is clicked.");
     });
     
     readBtn.setOnAction(e -> {
    	 System.out.println("Read button is clicked.");
     });
     updateBtn.setOnAction(e -> {
    	 System.out.println("Update button is clicked.");
    	
     });
     
     deleteBtn.setOnAction(e -> {
    	 System.out.println("Create button is clicked.");
     });
     
     
     
     testBtn.setOnAction(e -> {
    	 System.out.println("Test button is clicked.");
    	});
     // Add buttons to grid
     grid.add(createBtn, 0, 2);
     grid.add(readBtn, 1, 2);
     grid.add(updateBtn, 0, 3);
     grid.add(deleteBtn, 1, 3);
     grid.add(testBtn, 0, 4);

     // Scene and Stage
     Scene scene = new Scene(grid, 300, 250);
     stage.setTitle("User Page");
     stage.setScene(scene);
 }


 public void show() {
     stage.show();
 }
}