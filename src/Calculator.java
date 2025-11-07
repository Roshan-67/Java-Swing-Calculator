import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;
    private String operator = "";
    private double num1 = 0, num2 = 0;

    public Calculator() {
        setTitle("Basic Calculator");
        setSize(350, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 30));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        if (input.charAt(0) >= '0' && input.charAt(0) <= '9') {
            if (display.getText().equals("0"))
                display.setText(input);
            else
                display.setText(display.getText() + input);
        } else if (input.equals("C")) {
            display.setText("0");
            num1 = num2 = 0;
            operator = "";
        } else if (input.equals("=")) {
            num2 = Double.parseDouble(display.getText());
            switch (operator) {
                case "+": display.setText(num1 + num2 + ""); break;
                case "-": display.setText(num1 - num2 + ""); break;
                case "*": display.setText(num1 * num2 + ""); break;
                case "/": 
                    if (num2 == 0) display.setText("Error");
                    else display.setText(num1 / num2 + "");
                    break;
            }
            operator = "";
        } else {  
            num1 = Double.parseDouble(display.getText());
            operator = input;
            display.setText("0");
        }
    }

    public static void main(String[] args) {
        new Calculator().setVisible(true);
    }
}
