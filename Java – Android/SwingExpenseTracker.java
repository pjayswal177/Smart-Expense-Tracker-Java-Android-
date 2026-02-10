import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

class Expense {
    double amount;
    String category;
    String note;

    public Expense(double amount, String category, String note) {
        this.amount = amount;
        this.category = category;
        this.note = note;
    }
}

public class SwingExpenseTracker extends JFrame {
    private JTextField amountField, noteField;
    private JComboBox<String> categoryBox;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;
    private List<Expense> expenses = new ArrayList<>();

    public SwingExpenseTracker() {
        setTitle("Smart Expense Tracker (Desktop Preview)");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Expense"));

        // Amount Row (Label + Field & Calculator Button)
        inputPanel.add(new JLabel("Amount (INR):"));
        
        JPanel amountPanel = new JPanel(new BorderLayout(5, 0));
        amountField = new JTextField();
        JButton calcButton = new JButton("🧮");
        calcButton.setToolTipText("Open Calculator");
        calcButton.setPreferredSize(new Dimension(50, 25));
        
        amountPanel.add(amountField, BorderLayout.CENTER);
        amountPanel.add(calcButton, BorderLayout.EAST);
        inputPanel.add(amountPanel);

        // Category Row
        inputPanel.add(new JLabel("Category:"));
        String[] categories = {"Food", "Travel", "Shopping", "Bills", "Other"};
        categoryBox = new JComboBox<>(categories);
        inputPanel.add(categoryBox);

        // Note Row
        inputPanel.add(new JLabel("Note:"));
        noteField = new JTextField();
        inputPanel.add(noteField);

        // Add Button Row
        JButton addButton = new JButton("Add Expense");
        inputPanel.add(new JLabel("")); // Empty placeholder
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // Table Panel
        String[] columnNames = {"Category", "Amount", "Note"};
        tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Total Panel
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalLabel = new JLabel("Total Expense: ₹0.0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalPanel.add(totalLabel);
        add(totalPanel, BorderLayout.SOUTH);

        // Button Actions
        addButton.addActionListener(e -> addExpense());
        calcButton.addActionListener(e -> showCalculator());

        setVisible(true);
    }

    private void addExpense() {
        try {
            String amountStr = amountField.getText();
            if (amountStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an amount!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Allow simple expressions in text field too (e.g. "50+20")
            double amount = evaluateExpression(amountStr);
            
            String category = (String) categoryBox.getSelectedItem();
            String note = noteField.getText();

            Expense expense = new Expense(amount, category, note);
            expenses.add(expense);

            // Update Table
            tableModel.addRow(new Object[]{category, "₹" + amount, note});

            // Update Total
            updateTotal();

            // Clear Fields
            amountField.setText("");
            noteField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Amount! Enter number or simple math (e.g. 50+20)", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private double evaluateExpression(String expression) {
        try {
            // Remove spaces
            final String str = expression.replaceAll("\\s+", "");
            
            return new Object() {
                int pos = -1, ch;

                void nextChar() {
                    ch = (++pos < str.length()) ? str.charAt(pos) : -1;
                }

                boolean eat(int charToEat) {
                    while (ch == ' ') nextChar();
                    if (ch == charToEat) {
                        nextChar();
                        return true;
                    }
                    return false;
                }

                double parse() {
                    nextChar();
                    double x = parseExpression();
                    if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                    return x;
                }

                double parseExpression() {
                    double x = parseTerm();
                    for (;;) {
                        if      (eat('+')) x += parseTerm(); // addition
                        else if (eat('-')) x -= parseTerm(); // subtraction
                        else return x;
                    }
                }

                double parseTerm() {
                    double x = parseFactor();
                    for (;;) {
                        if      (eat('*')) x *= parseFactor(); // multiplication
                        else if (eat('/')) x /= parseFactor(); // division
                        else return x;
                    }
                }

                double parseFactor() {
                    if (eat('+')) return parseFactor(); // unary plus
                    if (eat('-')) return -parseFactor(); // unary minus

                    double x;
                    int startPos = this.pos;
                    if (eat('(')) { // parentheses
                        x = parseExpression();
                        eat(')');
                    } else if ((ch >= '0' && ch <= '9') || ch == '.') { // numbers
                        while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                        x = Double.parseDouble(str.substring(startPos, this.pos));
                    } else {
                        throw new RuntimeException("Unexpected: " + (char)ch);
                    }
                    return x;
                }
            }.parse();
        } catch (Exception e) {
            // Fallback: try parsing as simple double if expression parsing fails
            return Double.parseDouble(expression);
        }
    }

    private void updateTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        totalLabel.setText("Total Expense: ₹" + total);
    }

    // --- Calculator Dialog ---
    private void showCalculator() {
        JDialog calcDialog = new JDialog(this, "Calculator", true);
        calcDialog.setSize(250, 300);
        calcDialog.setLayout(new BorderLayout());

        JTextField display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        calcDialog.add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            buttonPanel.add(btn);
            
            btn.addActionListener(e -> {
                String cmd = e.getActionCommand();
                if (cmd.equals("=")) {
                    try {
                        // Simple manual evaluation since ScriptEngine might be tricky in minimal envs
                        // But let's try to use the evaluateExpression helper or simple logic
                        // For GUI simplicity, let's just put the result in main field
                        double result = evaluateExpression(display.getText());
                        amountField.setText(String.valueOf(result));
                        calcDialog.dispose();
                    } catch (Exception ex) {
                        display.setText("Error");
                    }
                } else if (cmd.equals("C")) {
                    display.setText("");
                } else {
                    display.setText(display.getText() + cmd);
                }
            });
        }
        
        calcDialog.add(buttonPanel, BorderLayout.CENTER);
        calcDialog.setLocationRelativeTo(this);
        calcDialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingExpenseTracker());
    }
}
