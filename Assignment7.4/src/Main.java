import javafx.application.Application;
import javafx.stage.Stage;
import datasource.JpaConnection;
import view.CurrencyView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        CurrencyView view = new CurrencyView();
        view.show(stage);
    }

    @Override
    public void stop() {
        JpaConnection.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}