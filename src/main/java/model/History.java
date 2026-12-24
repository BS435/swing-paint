package model;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
import java.util.Deque;

public class History {

    private static final int MAX_SIZE = 20;
    private final Deque<BufferedImage> undoStack = new ArrayDeque<>();
    private final Deque<BufferedImage> redoStack = new ArrayDeque<>();

    public void saveState(BufferedImage image) {
        saveState(image, true);
    }

    public void saveState(BufferedImage image, boolean clearRedo) {
        undoStack.push(copy(image));
        if (clearRedo) {
            redoStack.clear();
        }
        while (undoStack.size() > MAX_SIZE) {
            undoStack.removeLast();
        }
    }

    public BufferedImage undo(BufferedImage current) {
        if (undoStack.isEmpty()) {
            return null;
        }
        redoStack.push(copy(current));
        return undoStack.pop();
    }

    public BufferedImage redo(BufferedImage current) {
        if (redoStack.isEmpty()) {
            return null;
        }
        undoStack.push(copy(current));
        return redoStack.pop();
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    private BufferedImage copy(BufferedImage source) {
        BufferedImage copy = new BufferedImage(source.getWidth(), source.getHeight(), source.getType());
        Graphics2D g = copy.createGraphics();
        g.drawImage(source, 0, 0, null);
        g.dispose();
        return copy;
    }
}
