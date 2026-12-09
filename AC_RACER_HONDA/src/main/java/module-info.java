module cl.ac_racer_honda {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.ac_racer_honda to javafx.fxml;
    opens cl.ac_racer_honda.controller to javafx.fxml;
    opens cl.ac_racer_honda.model to javafx.base;

    exports cl.ac_racer_honda;
    exports cl.ac_racer_honda.controller;
    exports cl.ac_racer_honda.conexion;
    exports cl.ac_racer_honda.dao;
    exports cl.ac_racer_honda.model;
    exports cl.ac_racer_honda.repository;
}