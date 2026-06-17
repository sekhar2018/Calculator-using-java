import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {

    int boardWidth = 360;
    int boardHeight = 540;

    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "x",
            "4", "5", "6", "−",
            "1", "2", "3", "+",
            "0", "√", ".", "="
    };

    String[] rightSymbols = {"÷", "x", "−", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%", "√"};

    JFrame frame = new JFrame("Calculator");

    JLabel displayLabel = new JLabel();

    JPanel displayPanel = new JPanel();

    JPanel buttonPanel = new JPanel();

    String A = "0";
    String operator = null;
    boolean startNewNumber = false;

    Calculator() {

        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setOpaque(true);
        displayLabel.setText("0");

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);

        frame.add(displayPanel, BorderLayout.NORTH);

        buttonPanel.setLayout(new GridLayout(5, 4));
        buttonPanel.setBackground(customBlack);

        for (String buttonValue : buttonValues) {

            JButton button = new JButton(buttonValue);

            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topSymbols).contains(buttonValue)) {

                button.setBackground(customLightGray);
                button.setForeground(Color.BLACK);

            } else if (Arrays.asList(rightSymbols).contains(buttonValue)) {

                button.setBackground(customOrange);
                button.setForeground(Color.WHITE);

            } else {

                button.setBackground(customDarkGray);
                button.setForeground(Color.WHITE);
            }

            button.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    String value =
                            ((JButton) e.getSource()).getText();

                    // TOP BUTTONS
                    if (Arrays.asList(topSymbols).contains(value)) {

                        if (value.equals("AC")) {

                            clearAll();
                            displayLabel.setText("0");

                        }

                        else if (value.equals("+/-")) {

                            double num =
                                    Double.parseDouble(
                                            displayLabel.getText());

                            num *= -1;

                            displayLabel.setText(
                                    removeZeroDecimal(num)
                            );
                        }

                        else if (value.equals("%")) {

                            double num =
                                    Double.parseDouble(
                                            displayLabel.getText());

                            num /= 100;

                            displayLabel.setText(
                                    removeZeroDecimal(num)
                            );
                        }

                        else if (value.equals("√")) {

                            double num =
                                    Double.parseDouble(
                                            displayLabel.getText());

                            num = Math.sqrt(num);

                            displayLabel.setText(
                                    removeZeroDecimal(num)
                            );
                        }

                    }

                    // OPERATOR BUTTONS
                    else if (
                            Arrays.asList(rightSymbols)
                                    .contains(value)
                    ) {

                        if (!value.equals("=")) {

                            A = displayLabel.getText();

                            operator = value;

                            startNewNumber = true;

                        } else {

                            calculate();
                        }

                    }

                    // NUMBER BUTTONS
                    else {

                        if (startNewNumber) {

                            displayLabel.setText("0");

                            startNewNumber = false;
                        }

                        if (value.equals(".")) {

                            if (!displayLabel
                                    .getText()
                                    .contains(".")) {

                                displayLabel.setText(
                                        displayLabel.getText()
                                                + "."
                                );
                            }

                        } else {

                            if (displayLabel
                                    .getText()
                                    .equals("0")) {

                                displayLabel.setText(value);

                            } else {

                                displayLabel.setText(
                                        displayLabel
                                                .getText()
                                                + value
                                );
                            }
                        }
                    }
                }
            });

            buttonPanel.add(button);
        }

        frame.add(buttonPanel);

        frame.setVisible(true);
    }

    void calculate() {

        if (operator == null)
            return;

        double numA =
                Double.parseDouble(A);

        double numB =
                Double.parseDouble(
                        displayLabel.getText()
                );

        double result = 0;

        switch (operator) {

            case "+":
                result = numA + numB;
                break;

            case "−":
                result = numA - numB;
                break;

            case "x":
                result = numA * numB;
                break;

            case "÷":

                if (numB == 0) {

                    displayLabel.setText("Error");

                    return;
                }

                result = numA / numB;

                break;
        }

        displayLabel.setText(
                removeZeroDecimal(result)
        );

        operator = null;

        A = displayLabel.getText();
    }

    void clearAll() {

        A = "0";

        operator = null;

        startNewNumber = false;
    }

    String removeZeroDecimal(double num) {

        if (num % 1 == 0) {

            return Integer.toString(
                    (int) num
            );
        }

        return Double.toString(num);
    }

    public static void main(String[] args) {

        new Calculator();
    }
}