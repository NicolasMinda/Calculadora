module ec.edu.espoch.calculadoras {

    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.calculadoras to javafx.fxml;
    opens ec.edu.espoch.calculadoras.controller.interfaces to javafx.fxml;

    exports ec.edu.espoch.calculadoras;
}