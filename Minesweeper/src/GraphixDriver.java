import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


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
		lvlSelect.getItems().addAll(lvlEasy,lvlMed,lvlHard);
		root.getChildren().addAll(lvlSelect);
		
		
		
		
		
		Scene scene = new Scene(root,800,800);
		stage.setScene(scene);
		stage.show();
		
	}

}