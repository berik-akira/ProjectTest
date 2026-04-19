package org.example.colorapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RandomColorListener implements ActionListener {
    private JFrame frame;
    private Random random = new Random();
    private JLabel label;
    RandomColorListener (JFrame frame,JLabel label) {
        this.frame = frame;
        this.label =label;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int r = random.nextInt(256);
        int g = random.nextInt(256);
        int b = random.nextInt(256);

        Color randomColor = new Color(r, g, b);
        frame.getContentPane().setBackground(randomColor);
    }
}
