module mikems18.colorchooserlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens mikems18.colorchooserlab to javafx.fxml;
    exports mikems18.colorchooserlab;
}