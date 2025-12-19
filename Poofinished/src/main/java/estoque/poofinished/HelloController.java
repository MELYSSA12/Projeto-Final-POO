package estoque.poofinished;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
    @FXML
    private Spinner<Integer> spinnerQuantidade;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        //Configuração: (Mínimo, Máximo, Valor Inicial, Incremento)
        // Incremento (opcional): de quanto em quanto o valor muda (padrão é 1)
        SpinnerValueFactory<Integer> valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10);


        spinnerQuantidade.setValueFactory(valueFactory);}


}
}


