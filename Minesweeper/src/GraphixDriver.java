import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class GraphixDriver extends Application {

	public static void main() {
		launch();
	}
	
	//Game game = new Game();
	Button[][] btns = new Button[18][18];
	
	@Override
	public void start(Stage stage) {
		
		StackPane root = new StackPane();
		
		Font gridFont = Font.font("Arial",18);
		/**
		MenuButton lvlSelect = new MenuButton("Level"); // TODO default to med use combobox
		MenuItem lvlEasy = new MenuItem("Easy");
		MenuItem lvlMed = new MenuItem("Medium");
		MenuItem lvlHard = new MenuItem("Hard");
		lvlSelect.getItems().addAll(lvlEasy,lvlMed,lvlHard);
		**/
		
		// Setting up the grid
		VBox gridcol = new VBox();
		gridcol.setAlignment(Pos.CENTER);
		for (int i = 0; i < btns[0].length; i++) {
			HBox gridline = new HBox();
			gridline.setAlignment(Pos.CENTER);
			for (int j = 0; j < btns.length; j++) {
				btns[i][j] = new Button();
				btns[i][j].setMinSize(28,28);
				btns[i][j].setMaxSize(28,28);
				if (j%2==i%2) {
					btns[i][j].setStyle("-fx-background-color:#baa9d1");
				}
				else {
					btns[i][j].setStyle("-fx-background-color:#695880");
				}
	            gridline.getChildren().add(btns[i][j]);
	            Button thisBtn = btns[i][j];
	            thisBtn.setOnAction(e -> {
					thisBtn.setStyle("-fx-background-color:#9bc7e8");
				});
			}
			gridcol.getChildren().add(gridline);
		}
		

		root.getChildren().addAll(gridcol); // TODO add lvlSelect once we figure that out
		Scene scene = new Scene(root,800,800);
		stage.setScene(scene);
		stage.show();
		
	}

}