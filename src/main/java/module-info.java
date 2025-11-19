module org.example.sbopgave5temperaturkonverter {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.sbopgave5temperaturkonverter to javafx.fxml;
    exports org.example.sbopgave5temperaturkonverter;
}