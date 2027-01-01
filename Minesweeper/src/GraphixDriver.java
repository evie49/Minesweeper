import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

// TODO for later make btns a separate object import application
public class GraphixDriver extends Application {

	public static void main() {
		launch();
	}
	
	Board board = new Board();
	boolean firstClick = true; 
	Button[][] btns = new Button[18][18];
	
	@Override
	public void start(Stage stage) {
		
		System.out.println("RAN");
		StackPane root = new StackPane();
		
		Font gridFont = Font.font("Arial",13);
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
		String defaultStyle = "";
		for (int i = 0; i < btns[0].length; i++) {
			HBox gridline = new HBox();
			int x = i;
			gridline.setAlignment(Pos.CENTER);
			for (int j = 0; j < btns.length; j++) {
				int y = j; 
				btns[x][y] = new Button("");
				btns[x][y].setMinSize(37,37);
				btns[x][y].setMaxSize(37,37);
				if (x%2==y%2) {
					defaultStyle = "-fx-background-color:#baa9d1";
				}
				else {
					defaultStyle = "-fx-background-color:#695880";
				}
				btns[i][j].setStyle(defaultStyle);
	            gridline.getChildren().add(btns[i][j]);
	            Button thisBtn = btns[i][j];
	            String defStyl = defaultStyle;
	            thisBtn.setFont(gridFont);
	            thisBtn.setOnMouseEntered(e -> {
					thisBtn.setStyle("-fx-background-color:#9bc7e8");
				});
	            thisBtn.setOnMouseExited(e -> {
					thisBtn.setStyle(defStyl);
				});
	            // TODO solve double click
	            thisBtn.setOnMouseClicked(e -> {
	            	if (e.getButton() == MouseButton.SECONDARY) { // TODO make this prettier
	            		board.setFlagTile(x, y);
	            		if (board.getFlagTile(x, y)) {
	            			thisBtn.setText("");
	            		}
	            		else {
	            			thisBtn.setText("❌");
	            		}
	            	}
	            	if (e.getButton() == MouseButton.PRIMARY) {
	            		if (!board.getFlagTile(x, y)) {
	            			if (firstClick) {
		            			board.populate(x, y);
		            			firstClick = false; 
		            		}
	            			thisBtn.setText(Integer.toString(board.reveal(x,y))); // int of the board
	            			System.out.println("ok it ran");
	            		}
	            	}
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