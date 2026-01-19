import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Tạo một thành phần UI (Label)
        Label label = new Label("Chào mừng bạn đến với JavaFX!");

        // 2. Tạo Layout và thêm thành phần UI vào
        StackPane root = new StackPane();
        root.getChildren().add(label);

        // 3. Tạo Scene (Cảnh) với kích thước cụ thể
        Scene scene = new Scene(root, 400, 250);

        // 4. Thiết lập Stage (Cửa sổ chính)
        primaryStage.setTitle("Ứng dụng JavaFX đầu tiên");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Kích hoạt ứng dụng
        launch(args);
    }
}