package mikems18.colorchooserlab;





import javafx.scene.shape.Shape;
import java.text.NumberFormat;
import javafx.util.converter.NumberStringConverter;
import javafx.beans.binding.Bindings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ColorChooserController {
    // instance variables for interacting with GUI components
    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;
    @FXML private Slider alphaSlider;
    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;
    @FXML private TextField alphaTextField;
    @FXML private Shape swatch;

    // instance variables for managing
    private int red = 0;
    private int green = 0;
    private int blue = 0;
    private double alpha = 1.0;

    public void initialize() {
        for (Slider s : new Slider[]{ redSlider, greenSlider, blueSlider }) {
            s.setMin(0);
            s.setMax(255);
            s.setBlockIncrement(1);
            s.setSnapToTicks(true);
        }

        NumberFormat intFmt = NumberFormat.getIntegerInstance();
        intFmt.setGroupingUsed(false);
        NumberStringConverter intConverter = new NumberStringConverter(intFmt);


        Bindings.bindBidirectional(alphaTextField.textProperty(), alphaSlider.valueProperty(), intConverter);
        Bindings.bindBidirectional(redTextField.textProperty(),   redSlider.valueProperty(),   intConverter);
        Bindings.bindBidirectional(greenTextField.textProperty(), greenSlider.valueProperty(), intConverter);
        Bindings.bindBidirectional(blueTextField.textProperty(),  blueSlider.valueProperty(),  intConverter);

        redSlider.valueProperty().addListener((o, ov, nv) -> redSlider.setValue(clamp(nv.doubleValue())));
        greenSlider.valueProperty().addListener((o, ov, nv) -> greenSlider.setValue(clamp(nv.doubleValue())));
        blueSlider.valueProperty().addListener((o, ov, nv) -> blueSlider.setValue(clamp(nv.doubleValue())));

        alphaSlider.valueProperty().addListener((o, ov, nv) -> alphaSlider.setValue(clamp(nv.doubleValue())));
        swatch.fillProperty().bind(
                Bindings.createObjectBinding(() -> javafx.scene.paint.Color.rgb((int) Math.round(redSlider.getValue()), (int) Math.round(greenSlider.getValue()), (int) Math.round(blueSlider.getValue()), alphaSlider.getValue() / 255.0),
                        redSlider.valueProperty(), greenSlider.valueProperty(), blueSlider.valueProperty(), alphaSlider.valueProperty()
                )
        );
    }


    private double clamp(double v) {
        if (v < 0) return 0;
        if (v > 255) return 255;
        return v;
    }
}
