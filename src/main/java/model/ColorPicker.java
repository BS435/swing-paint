package view;

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import model.DrawingSettings;

public class ColorPicker extends JButton {

    public ColorPicker(DrawingSettings settings) {
        super("Color");

        addActionListener(e -> {
            Color color = JColorChooser.showDialog(this, "Choose a color", settings.getColor());
            if (color != null) { // null = canceló
                settings.setColor(color);
            }
        });
    }
}
