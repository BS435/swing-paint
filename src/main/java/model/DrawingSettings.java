package model;

import java.awt.Color;

public class DrawingSettings {

    private Color color = Color.BLACK;
    private int strokeWidth = 3; // grosor inicial

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public int getStrokeWidth() {
        return strokeWidth;
    }

    public void setStrokeWidth(int strokeWidth) {
        this.strokeWidth = strokeWidth;
    }
}