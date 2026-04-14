import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculator {
    public static void main(String[] args) {

        JFrame f = new JFrame("My first application");
        f.setSize(400, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new GridLayout(9, 1));

        // Text Fields
        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JTextField t3 = new JTextField();

        // Buttons
        JButton add = new JButton("Add");
        JButton sub = new JButton("Sub");
        JButton mul = new JButton("Multiply");
        JButton div = new JButton("Divide");
        JButton clear = new JButton("Clear");
        JButton exit = new JButton("Exit");

        // ADD
        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    t3.setText("" + (a + b));
                } catch (Exception ex) {
                    t3.setText("Invalid Input");
                }
            }
        });

        // SUBTRACT
        sub.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    t3.setText("" + (a - b));
                } catch (Exception ex) {
                    t3.setText("Invalid Input");
                }
            }
        });

        // MULTIPLY
        mul.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    t3.setText("" + (a * b));
                } catch (Exception ex) {
                    t3.setText("Invalid Input");
                }
            }
        });

        // DIVIDE
        div.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());

                    if (b == 0) {
                        t3.setText("Cannot divide by 0");
                    } else {
                        t3.setText("" + (a / b));
                    }
                } catch (Exception ex) {
                    t3.setText("Invalid Input");
                }
            }
        });

        // CLEAR
        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
            }
        });

        // EXIT
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Add components
        f.add(t1);
        f.add(t2);
        f.add(add);
        f.add(sub);
        f.add(mul);
        f.add(div);
        f.add(clear);
        f.add(exit);
        f.add(t3);

        f.setVisible(true);
    }
}