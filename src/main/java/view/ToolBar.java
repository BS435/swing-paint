package view;

import controller.MouseController;
import controller.ShortcutController;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import model.CircleTool;
import model.DrawingSettings;
import model.Eraser;
import model.Pencil;
import model.RectangleTool;
import model.Tool;

/** Barra de herramientas agrupada, inspirada en la cinta de Paint. */
public class ToolBar extends JToolBar {
    private static final Color RIBBON = new Color(239, 244, 252);
    private static final Color BORDER = new Color(190, 205, 224);

    public ToolBar(MouseController controller, DrawingSettings settings, ShortcutController shortcuts, Canvas canvas) {
        setFloatable(false);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
        setBackground(RIBBON);
        setLayout(new FlowLayout(FlowLayout.LEFT, 8, 5));
        ButtonGroup toolGroup = new ButtonGroup();
        JPanel tools = group("Tools");
        JButton pencil = iconButton("pencil", "Pencil", e -> setTool(controller, canvas, new Pencil(settings)));
        JButton eraser = iconButton("eraser", "Eraser", e -> setTool(controller, canvas, new Eraser(settings)));
        tools.add(pencil); tools.add(eraser); toolGroup.add(pencil); toolGroup.add(eraser); pencil.setSelected(true); add(tools);
        JPanel shapes = group("Formas");
        JButton rectangle = iconButton("rectangle", "Rectangle", e -> setTool(controller, canvas, new RectangleTool(settings)));
        JButton circle = iconButton("circle", "Ellipse", e -> setTool(controller, canvas, new CircleTool(settings)));
        shapes.add(rectangle); shapes.add(circle); toolGroup.add(rectangle); toolGroup.add(circle); add(shapes);
        JPanel size = group("Size");
        JLabel sample = new StrokeSample(settings);
        JSlider widthSlider = new JSlider(1, 20, settings.getStrokeWidth());
        widthSlider.setPreferredSize(new Dimension(112, 28)); widthSlider.setOpaque(false); widthSlider.setToolTipText("Stroke width");
        widthSlider.addChangeListener(e -> { settings.setStrokeWidth(widthSlider.getValue()); sample.repaint(); });
        size.add(sample); size.add(widthSlider); add(size);
        JPanel colors = group("Colors");
        ColorSwatch selected = new ColorSwatch(settings);
        colors.add(selected);
        colors.add(new ColorPalette(settings, () -> { selected.repaint(); setTool(controller, canvas, new Pencil(settings)); pencil.setSelected(true); }));
        ColorPicker picker = new ColorPicker(settings); picker.addActionListener(e -> selected.repaint()); colors.add(picker); add(colors);
    }
    private JPanel group(String title) { JPanel group = new JPanel(new FlowLayout(FlowLayout.LEFT, 3, 1)); group.setBackground(RIBBON); group.setBorder(BorderFactory.createTitledBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER), title, 0, 0, new Font("Segoe UI", Font.PLAIN, 11), new Color(71, 91, 116))); return group; }
    private JButton iconButton(String icon, String tooltip, ActionListener action) { JButton button = new JButton(); URL url = ToolBar.class.getResource("/icons/" + icon + ".png"); if (url != null) button.setIcon(new ImageIcon(url)); button.setPreferredSize(new Dimension(38, 38)); button.setFocusPainted(false); button.setToolTipText(tooltip); button.setBackground(new Color(248, 251, 255)); button.setBorder(BorderFactory.createLineBorder(BORDER)); button.addActionListener(action); return button; }
    private void setTool(MouseController controller, Canvas canvas, Tool tool) { controller.setTool(tool); canvas.setCurrentTool(tool); }
    private static class ColorSwatch extends JPanel { private final DrawingSettings settings; ColorSwatch(DrawingSettings settings) { this.settings = settings; setPreferredSize(new Dimension(34, 34)); setToolTipText("Active color"); setBorder(new EmptyBorder(3, 3, 3, 3)); } @Override protected void paintComponent(Graphics g) { super.paintComponent(g); int size = 29; int x = (getWidth()-size)/2, y = (getHeight()-size)/2; g.setColor(settings.getColor()); g.fillRect(x, y, size, size); g.setColor(Color.DARK_GRAY); g.drawRect(x, y, size-1, size-1); } }
    private static class StrokeSample extends JLabel { private final DrawingSettings settings; StrokeSample(DrawingSettings settings) { this.settings = settings; setPreferredSize(new Dimension(32, 28)); } @Override protected void paintComponent(Graphics g) { super.paintComponent(g); Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); g2.setColor(settings.getColor()); int width=Math.max(1,settings.getStrokeWidth()); g2.fillRoundRect(4,getHeight()/2-width/2,getWidth()-8,width,width,width); g2.dispose(); } }
}
