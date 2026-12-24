package model;

import java.awt.BasicStroke;
import java.awt.Graphics2D;

public abstract class ShapeTool implements Tool {

    protected final DrawingSettings settings;
    private int startX;
    private int startY;
    private int lastX;
    private int lastY;
    private boolean previewing;

    public ShapeTool(DrawingSettings settings) {
        this.settings = settings;
    }

    @Override
    public void press(Graphics2D g, int x, int y) {
        startX = x;
        startY = y;
        lastX = x;
        lastY = y;
        previewing = true;
    }

    @Override
    public void drag(Graphics2D g, int x, int y) {
        lastX = x;
        lastY = y;
    }

    @Override
    public void release(Graphics2D g, int x, int y) {
        previewing = false;
        prepare(g);
        draw(g, startX, startY, x, y);
    }

    @Override
    public void drawPreview(Graphics2D g) {
        if (!previewing) {
            return;
        }
        prepare(g);
        draw(g, startX, startY, lastX, lastY);
    }

    protected void prepare(Graphics2D g) {
        g.setColor(settings.getColor());
        g.setStroke(new BasicStroke(settings.getStrokeWidth(),
                BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
    }

    protected abstract void draw(Graphics2D g, int x1, int y1, int x2, int y2);
}
