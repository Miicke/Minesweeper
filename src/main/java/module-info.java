module com.miicke.minesweeper {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.miicke.minesweeper to javafx.fxml;
    exports com.miicke.minesweeper;
}