package view;

import controller.MouseController;
import controller.ResizeController;
import controller.ShortcutController;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.io.File;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import model.DrawingSettings;
import model.History;
import model.Pencil;

public class MainFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Paint");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel background = new JPanel(new FlowLayout(FlowLayout.LEFT, 1, 1));
            background.setBackground(new Color(225, 231, 240));
            Canvas canvas = new Canvas(900, 560);
            ResizeHandles handles = new ResizeHandles(canvas);
            background.add(handles);

            DrawingSettings settings = new DrawingSettings();
            History history = new History();
            Pencil pencil = new Pencil(settings);
            MouseController controller = new MouseController(canvas, pencil, history);
            ShortcutController shortcuts = new ShortcutController(canvas, history);
            ResizeController resizeController = new ResizeController(handles, shortcuts);
            canvas.setCurrentTool(pencil);
            canvas.addMouseListener(controller);
            canvas.addMouseMotionListener(controller);
            canvas.addMouseWheelListener(shortcuts);
            background.addMouseWheelListener(shortcuts);
            handles.addMouseListener(resizeController);
            handles.addMouseMotionListener(resizeController);
            canvas.addMouseMotionListener(resizeController);

            JScrollPane scroll = new JScrollPane(background);
            scroll.getVerticalScrollBar().setUnitIncrement(20);
            scroll.getHorizontalScrollBar().setUnitIncrement(20);
            window.add(scroll, BorderLayout.CENTER);

            JPanel top = new JPanel(new BorderLayout());
            top.setBackground(new Color(225, 235, 248));
            top.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(180, 200, 224)));
            top.add(createQuickBar(window, canvas, shortcuts), BorderLayout.NORTH);
            ToolBar toolBar = new ToolBar(controller, settings, shortcuts, canvas);
            shortcuts.install(toolBar);
            top.add(toolBar, BorderLayout.CENTER);
            window.add(top, BorderLayout.NORTH);

            JLabel status = new JLabel(statusText(canvas));
            status.setFont(status.getFont().deriveFont(12f));
            status.setForeground(new Color(75, 85, 99));
            status.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(190, 205, 224)), BorderFactory.createEmptyBorder(5, 8, 5, 8)));
            canvas.addPropertyChangeListener("canvasImageSize", e -> status.setText(statusText(canvas)));
            window.add(status, BorderLayout.SOUTH);
            window.setSize(1120, 760);
            window.setExtendedState(JFrame.MAXIMIZED_BOTH);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }

    private static JPanel createQuickBar(JFrame window, Canvas canvas, ShortcutController shortcuts) {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 3, 1));
        bar.setBackground(new Color(225, 235, 248));
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(225, 235, 248));
        menuBar.setBorderPainted(false);
        JMenu fileMenu = new JMenu("File");
        JMenuItem saveAs = new JMenuItem("Save as…");
        saveAs.addActionListener(e -> saveImage(window, canvas));
        fileMenu.add(saveAs); menuBar.add(fileMenu); bar.add(menuBar);
        bar.add(quickButton("undo", "Undo", e -> shortcuts.undo()));
        bar.add(quickButton("redo", "Redo", e -> shortcuts.redo()));
        return bar;
    }

    private static String statusText(Canvas canvas) {
        return "  Canvas: " + canvas.getImage().getWidth() + " × " + canvas.getImage().getHeight()
                + " px   ·   Ctrl + mouse wheel to zoom";
    }

    private static JButton quickButton(String iconName, String tooltip, java.awt.event.ActionListener action) {
        JButton button = new JButton();
        URL icon = MainFrame.class.getResource("/icons/" + iconName + ".png");
        if (icon != null) button.setIcon(new ImageIcon(icon));
        button.setToolTipText(tooltip); button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(3, 5, 3, 5));
        button.setContentAreaFilled(false); button.addActionListener(action);
        return button;
    }

    private static void saveImage(JFrame window, Canvas canvas) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save drawing as PNG");
        chooser.setFileFilter(new FileNameExtensionFilter("PNG image (*.png)", "png"));
        chooser.setSelectedFile(new File("dibujo.png"));
        if (chooser.showSaveDialog(window) != JFileChooser.APPROVE_OPTION) return;
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".png")) file = new File(file.getAbsolutePath() + ".png");
        try { ImageIO.write(canvas.getImage(), "png", file); }
        catch (Exception exception) { JOptionPane.showMessageDialog(window, "The file could not be saved.\n" + exception.getMessage(), "Save error", JOptionPane.ERROR_MESSAGE); }
    }
}
