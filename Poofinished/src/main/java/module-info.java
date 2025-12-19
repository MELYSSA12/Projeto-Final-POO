module estoque.poofinished {
    requires javafx.controls;
    requires javafx.fxml;


    opens estoque.poofinished to javafx.fxml;
    exports estoque.poofinished;
}