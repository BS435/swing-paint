package model;

import java.awt.BasicStroke;
import java.awt.Graphics2D;

public class Pencil implements Tool {

    private final DrawingSettings settings;
    private int lastX;
    private int lastY;

    public Pencil(DrawingSettings settings) {
        this.settings = settings;
    }

    @Override
    public void press(Graphics2D g, int x, int y) {
        g.setColor(settings.getColor());
        g.drawLine(x, y, x, y);
        lastX = x;
        lastY = y;
    }

    @Override
    public void drag(Graphics2D g, int x, int y) {
        g.setColor(settings.getColor());
        g.setStroke(new BasicStroke(settings.getStrokeWidth(),
        BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(lastX, lastY, x, y);
        lastX = x;
        lastY = y;
    }

    @Override
    public void release(Graphics2D g, int x, int y) {
    }
}