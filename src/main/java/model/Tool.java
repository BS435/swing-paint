package model;

import java.awt.Graphics2D;

public interface Tool {

    void press(Graphics2D g, int x, int y);
    void drag(Graphics2D g, int x, int y);
    void release(Graphics2D g, int x, int y);

    default void drawPreview(Graphics2D g) {
    }
}