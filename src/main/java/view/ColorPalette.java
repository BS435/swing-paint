package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import model.DrawingSettings;

public class ColorPalette extends JPanel {
    private static final int[] COLORS = {0x000000,0x666666,0x880015,0xED1C24,0xFF7F27,0xFFF200,0x22B14C,0x00A2E8,0x3F48CC,0xA349A4,0xFFFFFF,0xC3C3C3,0xB97A57,0xFFAEC9,0xFFC90E,0xEFE4B0,0xB5E61D,0x99D9EA,0x7092BE,0xC8BFE7};
    public ColorPalette(DrawingSettings settings, Runnable onColorSelected) { super(new GridLayout(2,10,2,2)); setOpaque(false); for(int rgb:COLORS)add(createColorButton(new Color(rgb),settings,onColorSelected)); setPreferredSize(new Dimension(198,38)); }
    private JButton createColorButton(Color color, DrawingSettings settings, Runnable onColorSelected) { JButton button=new JButton(); button.setPreferredSize(new Dimension(18,18)); button.setMinimumSize(new Dimension(18,18)); button.setMaximumSize(new Dimension(18,18)); button.setBackground(color); button.setOpaque(true); button.setContentAreaFilled(true); button.setFocusPainted(false); button.setBorder(BorderFactory.createLineBorder(new Color(120,130,145))); button.addActionListener(e->{settings.setColor(color);onColorSelected.run();}); return button; }
}
