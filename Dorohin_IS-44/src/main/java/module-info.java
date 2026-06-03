module by.mcsaltine.dorohin_is44 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens by.mcsaltine.dorohin_is44 to javafx.fxml;
    exports by.mcsaltine.dorohin_is44;
}