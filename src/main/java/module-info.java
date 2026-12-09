module com.example.pizzeriagabriela {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.datatransfer;
    requires java.sql;
    requires static lombok;


    opens com.example.pizzeriagabriela to javafx.fxml;
    opens service to javafx.fxml;
    opens entity to javafx.base;
    exports com.example.pizzeriagabriela;
}