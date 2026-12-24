package model;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

public class Eraser implements Tool {

    private final DrawingSettings settings;
    private int lastX;
    private int lastY;

    public Eraser(DrawingSettings settings) {
        this.settings = settings;
    }

    @Override
    public void press(Graphics2D g, int x, int y) {
        lastX = x;
        lastY = y;
        erase(g, x, y);
    }

    @Override
    public void drag(Graphics2D g, int x, int y) {
        erase(g, x, y);
    }

    @Override
    public void release(Graphics2D g, int x, int y) {
    }

    private void erase(Graphics2D g, int x, int y) {
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(settings.getStrokeWidth(),
                BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(lastX, lastY, x, y);
        lastX = x;
        lastY = y;
    }
}