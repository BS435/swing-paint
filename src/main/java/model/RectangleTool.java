package model;

import java.awt.BasicStroke;
import java.awt.Graphics2D;

public class RectangleTool extends ShapeTool {

    public RectangleTool(DrawingSettings settings) {
        super(settings);
    }

    @Override
    protected void prepare(Graphics2D g) {
        g.setColor(settings.getColor());
        // Un rectángulo debe conservar esquinas y extremos rectos.
        g.setStroke(new BasicStroke(settings.getStrokeWidth(),
                BasicStroke.CAP_SQUARE, BasicStroke.JOIN_MITER));
    }

    @Override
    protected void draw(Graphics2D g, int x1, int y1, int x2, int y2) {
        g.drawRect(Math.min(x1, x2), Math.min(y1, y2),
                   Math.abs(x2 - x1), Math.abs(y2 - y1));
    }
}
