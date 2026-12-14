import datasource.JpaConnection;
import javafx.application.Application;
import javafx.stage.Stage;
import view.CurrencyView;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        CurrencyView view = new CurrencyView();
        view.start(primaryStage);
    }

    @Override
    public void stop() {
        JpaConnection.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}