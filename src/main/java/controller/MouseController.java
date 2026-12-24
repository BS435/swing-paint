package controller;

import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import model.History;
import model.Tool;
import view.Canvas;

public class MouseController extends MouseAdapter {

    private final Canvas canvas;
    private Tool currentTool;
    private final History history;

    public MouseController(Canvas canvas, Tool tool, History history) {
        this.canvas = canvas;
        this.currentTool = tool;
        this.history = history;
    }

    public void setTool(Tool tool) {
        currentTool = tool;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        history.saveState(canvas.getImage());
        Graphics2D g = canvas.getImage().createGraphics();
        currentTool.press(g, toImage(e.getX()), toImage(e.getY()));
        g.dispose();
        canvas.repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        Graphics2D g = canvas.getImage().createGraphics();
        currentTool.drag(g, toImage(e.getX()), toImage(e.getY()));
        g.dispose();
        canvas.repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Graphics2D g = canvas.getImage().createGraphics();
        currentTool.release(g, toImage(e.getX()), toImage(e.getY()));
        g.dispose();
        canvas.repaint();
    }

    private int toImage(int coordinate) {
        return (int) (coordinate / canvas.getZoom());
    }
}
