package org.example.colorapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorListener implements ActionListener {
    Color color;
    JFrame frame;
    JLabel label;
    ColorListener (Color color,JFrame frame, JLabel label) {
        this.color = color;
        this.frame = frame;
        this.label = label;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        frame.getContentPane().setBackground(this.color);
    }
}
