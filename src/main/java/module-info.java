module org.example.crapsgame2026 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.crapsgame2026 to javafx.fxml;
    exports org.example.crapsgame2026;
}