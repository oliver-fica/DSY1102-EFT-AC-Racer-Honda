module cl.ac_racer_honda {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.ac_racer_honda to javafx.fxml;
    exports cl.ac_racer_honda;
    exports cl.ac_racer_honda.controller;
    opens cl.ac_racer_honda.controller to javafx.fxml;
}