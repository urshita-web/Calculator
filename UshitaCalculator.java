import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UshitaCalculator extends JFrame implements ActionListener, KeyListener {

    private JTextField display;
    private JLabel historyLabel;
    private JPanel panel;
                // MADE BY URSHITA

    private String[] buttons = {
            "C", "√", "%", "DEL",
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
    };

    private double num1 = 0, result = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    // --- PROFESSIONAL COLOR PALETTE ---
    private final Color bgDark = new Color(24, 24, 24); // Main background
    private final Color btnNum = new Color(45, 45, 45); // Number buttons
    private final Color btnSpecial = new Color(38, 38, 38); // C, DEL, √, %
    private final Color btnOp = new Color(55, 55, 55); // + - * /
    private final Color btnAccent = new Color(0, 103, 192); // Cobalt Blue "="
    private final Color textWhite = new Color(255, 255, 255);
    private final Color textDim = new Color(160, 160, 160); // History text

    public UshitaCalculator() {
        setTitle("UshitaCalculator");
        setSize(360, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bgDark);

        // Header Section
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        historyLabel = new JLabel(" ");
        historyLabel.setForeground(textDim);
        historyLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        historyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        historyLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 0, 20));

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Segoe UI", Font.BOLD, 48));
        display.setBackground(bgDark);
        display.setForeground(textWhite);
        display.setBorder(BorderFactory.createEmptyBorder(0, 10, 15, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.addKeyListener(this);

        header.add(historyLabel);
        header.add(display);
        add(header, BorderLayout.NORTH);

        // Button Grid Section
        panel = new JPanel(new GridLayout(5, 4, 3, 3)); // Tight 3px spacing
        panel.setBackground(bgDark);
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        for (String b : buttons) {
            panel.add(createStyledButton(b));
        }

        add(panel, BorderLayout.CENTER);

        display.setFocusable(true);
        display.requestFocusInWindow();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        btn.setFocusable(false);
        btn.setForeground(textWhite);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);

        // Assigning Professional Colors
        if (text.matches("[0-9.]")) {
            btn.setBackground(btnNum);
        } else if (text.equals("=")) {
            btn.setBackground(btnAccent);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        } else if (text.matches("[+\\-*/]")) {
            btn.setBackground(btnOp);
        } else {
            btn.setBackground(btnSpecial);
        }

        // Add Hover Effect
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(btn.getBackground().brighter());
            }

            public void mouseExited(MouseEvent e) {
                // Return to original color logic
                if (text.matches("[0-9.]"))
                    btn.setBackground(btnNum);
                else if (text.equals("="))
                    btn.setBackground(btnAccent);
                else if (text.matches("[+\\-*/]"))
                    btn.setBackground(btnOp);
                else
                    btn.setBackground(btnSpecial);
            }
        });

        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        handleInput(e.getActionCommand());
    }

    private void handleInput(String input) {
        try {
            if (input.matches("[0-9.]")) {
                if (startNewNumber || display.getText().equals("0")) {
                    display.setText(input);
                    startNewNumber = false;
                } else {
                    display.setText(display.getText() + input);
                }
            } else if (input.equals("C")) {
                display.setText("0");
                historyLabel.setText(" ");
                num1 = 0;
                operator = "";
            } else if (input.equals("DEL")) {
                String val = display.getText();
                if (val.length() > 0)
                    display.setText(val.substring(0, val.length() - 1));
                if (display.getText().isEmpty() || display.getText().equals("-"))
                    display.setText("0");
            } else if (input.equals("√")) {
                double val = Double.parseDouble(display.getText());
                historyLabel.setText("sqrt(" + val + ")");
                display.setText(formatResult(Math.sqrt(val)));
                startNewNumber = true;
            } else if (input.equals("%")) {
                double val = Double.parseDouble(display.getText());
                display.setText(formatResult(val / 100));
                startNewNumber = true;
            } else if (input.matches("[+\\-*/]")) {
                num1 = Double.parseDouble(display.getText());
                operator = input;
                historyLabel.setText(formatResult(num1) + " " + operator);
                startNewNumber = true;
            } else if (input.equals("=") || input.equals("Enter")) {
                double num2 = Double.parseDouble(display.getText());
                historyLabel.setText(historyLabel.getText() + " " + formatResult(num2) + " =");
                calculate(num2);
                startNewNumber = true;
            }
        } catch (Exception ex) {
            display.setText("Error");
            startNewNumber = true;
        }
    }

    private void calculate(double num2) {
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                result = num2 != 0 ? num1 / num2 : 0;
                break;
            default:
                result = num2;
        }
        display.setText(formatResult(result));
        num1 = result;
    }

    private String formatResult(double d) {
        if (d == (long) d)
            return String.format("%d", (long) d);
        else
            return String.format("%s", d);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        if (Character.isDigit(c) || c == '.' || "+-*/%".indexOf(c) != -1) {
            handleInput(String.valueOf(c));
        } else if (c == KeyEvent.VK_ENTER) {
            handleInput("=");
        } else if (c == KeyEvent.VK_BACK_SPACE) {
            handleInput("DEL");
        } else if (c == KeyEvent.VK_ESCAPE) {
            handleInput("C");
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UshitaCalculator());
    }
}
