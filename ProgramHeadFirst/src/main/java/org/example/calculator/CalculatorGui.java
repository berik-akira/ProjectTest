package org.example.calculator;

import javax.swing.*;
import java.awt.*;

public class CalculatorGui {
    private JFrame frame;
    private JTextField display;
    private JButton clearButton;
    private JButton plusButton;
    private JButton minusButton;
    private JButton multiplyButton;
    private JButton divideButton;
    private JButton equalsButton;


    private JButton[] digitButtons = new JButton[10];
    public JButton[] getDigitButtons() {
        return digitButtons;
    }

    public JTextField getDisplay() { return display; }
    public JButton getPlusButton() { return plusButton; }
    public JButton getMinusButton() { return minusButton; }
    public JButton getMultiplyButton() { return multiplyButton; }
    public JButton getDivideButton() { return divideButton; }

    public JButton getEqualsButton() { return equalsButton; }
    public JButton getClearButton() { return clearButton; }

    public void buildGui(){
        frame = new JFrame("CALCULATOR");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());


        display = new JTextField(10);
        frame.add(display);
//
        for (int i =0; i <10;i++) {
            digitButtons[i] = new JButton(String.valueOf(i));
            frame.add(digitButtons[i]);
        }
        multiplyButton = new JButton("*");
        clearButton = new JButton("C");
        minusButton = new JButton("-");
        divideButton = new JButton("/");
        plusButton = new JButton("+");
        equalsButton = new JButton("=");


        frame.add(minusButton);
        frame.add(divideButton);
        frame.add(multiplyButton);
        frame.add(plusButton);
        frame.add(equalsButton);
        frame.add(clearButton);
        new CalculatorController(this);
        frame.setVisible(true);
    }
}
