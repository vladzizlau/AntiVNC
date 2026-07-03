module AntiVNC {
    requires java.desktop;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires javafx.graphics;
    requires com.sun.jna.platform;
    requires com.sun.jna;

    opens org.antivnc to javafx.fxml;
    exports org.antivnc;

}