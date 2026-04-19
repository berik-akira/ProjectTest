package org.example.calculator;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController {
    private final JButton[] digitButtons;
    private final JTextField display;
    private final JButton plusButton;
    private final JButton minusButton;
    private final JButton divideButton;
    private final JButton multiplyButton;
    private final JButton equalsButton;
    private final JButton clearButton;
    int firstNumber;
    int secondNumber;
    String operator;

    CalculatorController(CalculatorGui gui) {
        this.digitButtons = gui.getDigitButtons();
        this.display = gui.getDisplay();
        this.plusButton = gui.getPlusButton();
        this.minusButton = gui.getMinusButton();
        this.multiplyButton = gui.getMultiplyButton();
        this.divideButton = gui.getDivideButton();
        this.equalsButton = gui.getEqualsButton();
        this.clearButton = gui.getClearButton();
        initListeners();
    }

    private void appendDigit(String digit) {
        display.setText(display.getText() + digit);
    }
    private void setOperator(String operator){
        String text = display.getText();

        if (text.isEmpty()) {
            return;
        }
        firstNumber = Integer.parseInt(display.getText());
        this.operator = operator;
        display.setText("");
    }
    private void initListeners () {
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                firstNumber = 0;
                secondNumber = 0;
                operator = null;
                display.setText("");
            }
        });


        for (int i = 0; i < digitButtons.length; i++) {
            int digit = i;
            digitButtons[i].addActionListener(e -> {
                appendDigit(String.valueOf(digit));
            });
        }
        plusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               setOperator("+");
            }
        });
        minusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               setOperator("-");
            }
        });
        divideButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setOperator("/");
            }
        });
        multiplyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setOperator("*");
            }
        });
        equalsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = display.getText();
                if (text.isEmpty()) {
                    return;
                }
                secondNumber = Integer.parseInt(display.getText());
                if("+".equals(operator)){
                int result = firstNumber + secondNumber;
                    display.setText(String.valueOf(result));
                }
                if("-".equals(operator)){
                    int result = firstNumber - secondNumber;
                    display.setText(String.valueOf(result));
                }
                if("/".equals(operator)){
                    if(secondNumber == 0){
                        display.setText("Error");
                        operator =null;
                        firstNumber =0;
                        secondNumber=0;

                    }else {
                        int result = firstNumber / secondNumber;
                        display.setText(String.valueOf(result));
                    }
                }
                if("*".equals(operator)){
                    int result = firstNumber * secondNumber;
                    display.setText(String.valueOf(result));
                }
                operator =null;
                firstNumber = 0;
                secondNumber = 0;
            }
        });
    }
}
