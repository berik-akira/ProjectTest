package org.example.colorapp;

import javax.swing.*;
import java.awt.*;

public class SimpleGui {
    private JFrame frame;
    private JButton redButton;
    private JButton greenButton;
    private JButton randomButton;
    private JButton blueButton;
    private JLabel label;
    private JTextField textField;
    private JButton textButton;

    public JFrame getFrame() { return frame; }
    public JLabel getLabel() { return label; }
    public JButton getRedButton() { return redButton; }
    public JButton getGreenButton() { return greenButton; }
    public JButton getBlueButton() { return blueButton; }
    public JButton getRandomButton() { return randomButton; }
    public JTextField getTextField() { return textField; }
    public JButton getTextButton() { return textButton; }
    public void buildGui() {
        frame = new JFrame("COLOR");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        textField = new JTextField(15);
        label = new JLabel("choose color");
        redButton = new JButton("red");
        blueButton = new JButton("blue");
        greenButton = new JButton("green");
        randomButton = new JButton("random");
        textButton = new JButton("Показать текст");
        frame.add(textButton);
        frame.add(textField);
        frame.add(label);
        frame.add(randomButton);
        frame.add(redButton);
        frame.add(greenButton);
        frame.add(blueButton);
        Controller controller = new Controller(this);
        frame.setVisible(true);
    }
}
