import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui implements ActionListener {
    JButton redButton;
    JButton blueButton;
    JFrame frame;

    public void go(){
        frame = new JFrame();
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        redButton = new JButton("Red");
        blueButton = new JButton("Blue");
        frame.setLayout(new FlowLayout());
        frame.add(redButton);
        frame.add(blueButton);
        frame.getContentPane().setBackground(Color.BLACK);
        redButton.addActionListener(this);
        blueButton.addActionListener(this);
        frame.setVisible(true);


    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.redButton) {
            frame.getContentPane().setBackground(Color.RED);
        }

        if (e.getSource() == this.blueButton) {
            frame.getContentPane().setBackground(Color.BLUE);
        }
    }
}
