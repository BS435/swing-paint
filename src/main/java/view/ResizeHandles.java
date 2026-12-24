package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import javax.swing.JPanel;

public class ResizeHandles extends JPanel {

    public static final int HANDLE_SIZE = 5;
    private static final int MARGIN = 5;

    private final Canvas canvas;
    private int previewWidth = -1;
    private int previewHeight = -1;

    public ResizeHandles(Canvas canvas) {
        this.canvas = canvas;
        setLayout(null);
        setOpaque(false);
        add(canvas);
        updateLayout();
    }

    public Canvas getCanvas() {
        return canvas;
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension size = canvas.getPreferredSize();
        int width = size.width + MARGIN;
        int height = size.height + MARGIN;
        if (hasPreview()) {
            width = Math.max(width, (int) Math.round(previewWidth * canvas.getZoom()) + MARGIN);
            height = Math.max(height, (int) Math.round(previewHeight * canvas.getZoom()) + MARGIN);
        }
        return new Dimension(width, height);
    }

    @Override
    public void doLayout() {
        Dimension size = canvas.getPreferredSize();
        if (canvas.getX() != 0 || canvas.getY() != 0
                || canvas.getWidth() != size.width || canvas.getHeight() != size.height) {
            canvas.setBounds(0, 0, size.width, size.height);
        }
        super.doLayout();
    }

    public void updateLayout() {
        invalidate();
        revalidate();
        repaint();
        if (getParent() != null) {
            getParent().revalidate();
            getParent().repaint();
        }
    }

    public void setPreviewSize(int width, int height) {
        previewWidth = width;
        previewHeight = height;
        updateLayout();
    }

    public void clearPreview() {
        previewWidth = -1;
        previewHeight = -1;
        updateLayout();
    }

    public boolean hasPreview() {
        return previewWidth >= 0 && previewHeight >= 0;
    }

    public Rectangle getRightHandle() {
        Dimension size = canvas.getPreferredSize();
        int x = size.width + (MARGIN - HANDLE_SIZE) / 2;
        int y = size.height / 2 - HANDLE_SIZE / 2;
        return new Rectangle(x, y, HANDLE_SIZE, HANDLE_SIZE);
    }

    public Rectangle getBottomHandle() {
        Dimension size = canvas.getPreferredSize();
        int x = size.width / 2 - HANDLE_SIZE / 2;
        int y = size.height + (MARGIN - HANDLE_SIZE) / 2;
        return new Rectangle(x, y, HANDLE_SIZE, HANDLE_SIZE);
    }

    public Rectangle getCornerHandle() {
        Dimension size = canvas.getPreferredSize();
        int x = size.width + (MARGIN - HANDLE_SIZE) / 2;
        int y = size.height + (MARGIN - HANDLE_SIZE) / 2;
        return new Rectangle(x, y, HANDLE_SIZE, HANDLE_SIZE);
    }

    public Cursor cursorForPoint(int x, int y) {
        if (getCornerHandle().contains(x, y)) {
            return Cursor.getPredefinedCursor(Cursor.NW_RESIZE_CURSOR);
        }
        if (getRightHandle().contains(x, y)) {
            return Cursor.getPredefinedCursor(Cursor.E_RESIZE_CURSOR);
        }
        if (getBottomHandle().contains(x, y)) {
            return Cursor.getPredefinedCursor(Cursor.S_RESIZE_CURSOR);
        }
        return Cursor.getDefaultCursor();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g.create();
        drawHandles(g2);
        drawPreview(g2);
        g2.dispose();
    }

    private void drawHandles(Graphics2D g2) {
        drawHandle(g2, getRightHandle());
        drawHandle(g2, getBottomHandle());
        drawHandle(g2, getCornerHandle());
    }

    private void drawHandle(Graphics2D g2, Rectangle handle) {
        g2.setColor(Color.WHITE);
        g2.fillRect(handle.x, handle.y, handle.width, handle.height);
        g2.setColor(Color.BLACK);
        g2.drawRect(handle.x, handle.y, handle.width - 1, handle.height - 1);
    }

    private void drawPreview(Graphics2D g2) {
        if (!hasPreview()) {
            return;
        }
        int width = Math.max(1, (int) Math.round(previewWidth * canvas.getZoom()));
        int height = Math.max(1, (int) Math.round(previewHeight * canvas.getZoom()));
        float[] dash = {4f, 4f};
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_MITER, 10f, dash, 0f));
        g2.drawRect(0, 0, width - 1, height - 1);
    }
}
