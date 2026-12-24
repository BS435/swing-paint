package model;

import java.awt.Graphics2D;

public class CircleTool extends ShapeTool {

    public CircleTool(DrawingSettings settings) {
        super(settings);
    }

    @Override
    protected void draw(Graphics2D g, int x1, int y1, int x2, int y2) {
        g.drawOval(Math.min(x1, x2), Math.min(y1, y2),
                   Math.abs(x2 - x1), Math.abs(y2 - y1));
    }
}