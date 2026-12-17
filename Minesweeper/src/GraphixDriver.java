import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox; 
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.geometry.Pos; 


public class GraphixDriver extends Application {

	public static void main() {
		launch();
	}
	
	@Override
	public void start(Stage stage) {
		
		StackPane root = new StackPane();
		MenuButton lvlSelect = new MenuButton("Level"); // TODO default to med use combobox
		MenuItem lvlEasy = new MenuItem("Easy");
		MenuItem lvlMed = new MenuItem("Medium");
		MenuItem lvlHard = new MenuItem("Hard");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		Scene scene = new Scene(root,800,800);
		stage.setScene(scene);
		stage.show();
		
	}

}