package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import model.Tool;

public class Canvas extends JPanel {

    private BufferedImage image;
    private Tool currentTool;
    private double zoom = 1.0;

    public Canvas(int width, int height) {
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        clearImage();
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(new Color(174, 184, 197)));
        updateSize();
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage newImage) {
        Dimension previousSize = new Dimension(image.getWidth(), image.getHeight());
        image = newImage;
        updateSize();
        firePropertyChange("canvasImageSize", previousSize,
                new Dimension(image.getWidth(), image.getHeight()));
    }

    public void resizeImage(int width, int height) {
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = newImage.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);
        g.drawImage(image, 0, 0, null);
        g.dispose();
        setImage(newImage);
    }

    public void setCurrentTool(Tool tool) {
        this.currentTool = tool;
    }

    public double getZoom() {
        return zoom;
    }

    public void setZoom(double value) {
        zoom = Math.max(0.25, Math.min(8.0, value)); // límites
        updateSize();
    }

    public void updateSize() {
        setPreferredSize(new Dimension(
                (int) Math.round(image.getWidth() * zoom),
                (int) Math.round(image.getHeight() * zoom)));
        revalidate();
        repaint();
        if (getParent() != null) {
            getParent().revalidate();
            getParent().repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.scale(zoom, zoom);
        g2.drawImage(image, 0, 0, null);
        if (currentTool != null) {
            currentTool.drawPreview(g2);
        }
        g2.dispose();
    }

    private void clearImage() {
        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, image.getWidth(), image.getHeight());
        g.dispose();
    }
}
