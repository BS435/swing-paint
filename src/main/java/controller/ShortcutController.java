package controller;

import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import model.History;
import view.Canvas;

public class ShortcutController extends MouseAdapter {

    private final Canvas canvas;
    private final History history;

    public ShortcutController(Canvas canvas, History history) {
        this.canvas = canvas;
        this.history = history;
    }

    public void undo() {
        BufferedImage restored = history.undo(canvas.getImage());
        if (restored != null) {
            canvas.setImage(restored);
        }
    }

    public void redo() {
        BufferedImage restored = history.redo(canvas.getImage());
        if (restored != null) {
            canvas.setImage(restored);
        }
    }

    public void resizeCanvas(int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }
        history.saveState(canvas.getImage(), false);
        canvas.resizeImage(width, height);
    }

    public void install(JComponent component) {
        component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK), "undo");
        component.getActionMap().put("undo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                undo();
            }
        });

        component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_Y, InputEvent.CTRL_DOWN_MASK), "redo");
        component.getActionMap().put("redo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                redo();
            }
        });
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        if (e.isControlDown()) {
            double factor = e.getWheelRotation() < 0 ? 1.25 : 0.8;
            canvas.setZoom(canvas.getZoom() * factor);
        } else if (e.getComponent() == canvas) {
            canvas.getParent().dispatchEvent(
                    SwingUtilities.convertMouseEvent(canvas, e, canvas.getParent()));
        }
    }
}
