package application;
import javafx.application.Application;
import javafx.stage.Stage;
import view.UserPage;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			// Create and show the UserPage
	        UserPage userPage = new UserPage(primaryStage);
	        userPage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
