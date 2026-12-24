package controller;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import view.Canvas;
import view.ResizeHandles;

public class ResizeController extends MouseAdapter {

    private enum Direction {
        WIDTH, HEIGHT, BOTH
    }

    private final ResizeHandles handles;
    private final Canvas canvas;
    private final ShortcutController shortcuts;

    private Direction direction;
    private int startX;
    private int startY;
    private int startWidth;
    private int startHeight;
    private int newWidth;
    private int newHeight;

    public ResizeController(ResizeHandles handles, ShortcutController shortcuts) {
        this.handles = handles;
        this.canvas = handles.getCanvas();
        this.shortcuts = shortcuts;
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        updateCursor(e);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() != MouseEvent.BUTTON1) {
            return;
        }
        Direction hit = directionAt(e.getX(), e.getY());
        if (hit == null) {
            return;
        }
        direction = hit;
        startX = e.getX();
        startY = e.getY();
        startWidth = canvas.getImage().getWidth();
        startHeight = canvas.getImage().getHeight();
        newWidth = startWidth;
        newHeight = startHeight;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (direction == null) {
            return;
        }
        double zoom = canvas.getZoom();
        int deltaX = (int) Math.round((e.getX() - startX) / zoom);
        int deltaY = (int) Math.round((e.getY() - startY) / zoom);

        newWidth = direction == Direction.HEIGHT ? startWidth : Math.max(1, startWidth + deltaX);
        newHeight = direction == Direction.WIDTH ? startHeight : Math.max(1, startHeight + deltaY);
        handles.setPreviewSize(newWidth, newHeight);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (direction == null) {
            return;
        }
        direction = null;
        handles.clearPreview();
        if (newWidth != startWidth || newHeight != startHeight) {
            shortcuts.resizeCanvas(newWidth, newHeight);
        }
        updateCursor(e);
    }

    private Direction directionAt(int x, int y) {
        if (handles.getCornerHandle().contains(x, y)) {
            return Direction.BOTH;
        }
        if (handles.getRightHandle().contains(x, y)) {
            return Direction.WIDTH;
        }
        if (handles.getBottomHandle().contains(x, y)) {
            return Direction.HEIGHT;
        }
        return null;
    }

    private void updateCursor(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        if (e.getComponent() != handles) {
            java.awt.Point p = SwingUtilities.convertPoint(e.getComponent(), x, y, handles);
            x = p.x;
            y = p.y;
        }
        Cursor cursor = handles.cursorForPoint(x, y);
        if (handles.getCursor() != cursor) {
            handles.setCursor(cursor);
            canvas.setCursor(cursor);
        }
    }
}
