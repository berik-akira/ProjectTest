package org.example.colorapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controller {
    private final JFrame frame;
    private final JLabel label;
    private JButton redButton;
    private JButton greenButton;
    private JButton blueButton;
    private JButton randomButton;
    private JTextField textField;
    private JButton textbutton;

    Controller(SimpleGui gui) {
        this.frame = gui.getFrame();
        this.label = gui.getLabel();
        this.redButton = gui.getRedButton();
        this.greenButton = gui.getGreenButton();
        this.blueButton = gui.getBlueButton();
        this.randomButton = gui.getRandomButton();
        this.textField = gui.getTextField();
        this.textbutton = gui.getTextButton();

        initListeners();
    }
    public void initListeners() {
        redButton.addActionListener(new ColorListener(Color.RED, frame,label));
        greenButton.addActionListener(new ColorListener(Color.GREEN, frame,label));
        blueButton.addActionListener(new ColorListener(Color.BLUE,frame,label));
        randomButton.addActionListener(new RandomColorListener(frame,label));
        textbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String text = textField.getText().trim();
                if (text.isEmpty())
                    label.setText("Напишите что то");
                else
                    label.setText(text);
            }
        });
    }
}