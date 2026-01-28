package com.kodnest.Product_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class WavePanel extends JPanel {

	public WavePanel() {
	    setPreferredSize(new Dimension(900, 120));
	    setBackground(new Color(190, 200, 255)); // light wave color
	    setOpaque(true); // 🔥 IMPORTANT
	}


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        // BACK WAVE
        GeneralPath wave1 = new GeneralPath();
        wave1.moveTo(0, h * 0.45);
        wave1.curveTo(w * 0.25, h * 0.25, w * 0.5, h * 0.7, w, h * 0.4);
        wave1.lineTo(w, h);
        wave1.lineTo(0, h);
        wave1.closePath();
        g2.setColor(new Color(190, 200, 255));
        g2.fill(wave1);

        // MIDDLE WAVE
        GeneralPath wave2 = new GeneralPath();
        wave2.moveTo(0, h * 0.6);
        wave2.curveTo(w * 0.3, h * 0.4, w * 0.6, h * 0.9, w, h * 0.55);
        wave2.lineTo(w, h);
        wave2.lineTo(0, h);
        wave2.closePath();
        g2.setColor(new Color(150, 170, 255));
        g2.fill(wave2);

        // FRONT WAVE
        GeneralPath wave3 = new GeneralPath();
        wave3.moveTo(0, h * 0.7);
        wave3.curveTo(w * 0.35, h * 0.55, w * 0.65, h * 1.05, w, h * 0.7);
        wave3.lineTo(w, h);
        wave3.lineTo(0, h);
        wave3.closePath();
        g2.setColor(new Color(120, 140, 255));
        g2.fill(wave3);
    }
}
