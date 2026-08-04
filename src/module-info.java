/**
 * 
 */
/**
 * 
 */
module Javafx {
	requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports javafx.application.gui;
    opens javafx.application.gui to javafx.fxml;
}
