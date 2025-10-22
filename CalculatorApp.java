import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * CalculatorApp - standalone Swing calculator with a modern look.
 * Requires FlatLaf on the classpath.
 */
public class CalculatorApp extends JFrame {
    private final JTextField display = new JTextField("0");
    private String currentOp = "";
    private double operand = 0;
    private boolean startNewNumber = true;

    public CalculatorApp() {
        super("Calculator");
        initUI();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 600);
        setLocationRelativeTo(null);
    }

    private void initUI() {
        // Top-level styling
        setLayout(new BorderLayout());
        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(new EmptyBorder(24, 24, 24, 24));
        content.setBackground(new Color(245, 247, 249));
        add(content, BorderLayout.CENTER);

        // Card container
        RoundedPanel card = new RoundedPanel(20, Color.white);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        content.add(card, BorderLayout.CENTER);

        // Display area with gradient background
        GradientPanel displayPanel = new GradientPanel(new Color(142, 72, 255), new Color(168, 110, 255));
        displayPanel.setPreferredSize(new Dimension(360, 140));
        displayPanel.setLayout(new BorderLayout());
        displayPanel.setBorder(new EmptyBorder(10, 18, 10, 18));

        display.setFont(new Font("Segoe UI", Font.BOLD, 40));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setOpaque(false);
        display.setBorder(null);
        display.setForeground(Color.white);
        display.setEditable(false);

        displayPanel.add(display, BorderLayout.CENTER);
        card.add(displayPanel, BorderLayout.NORTH);

        // Buttons
        JPanel btnGrid = new JPanel(new GridBagLayout());
        btnGrid.setOpaque(false);
        btnGrid.setBorder(new EmptyBorder(18, 0, 0, 0));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;

        String[][] labels = {
                {"AC", "Back", "÷"},
                {"7", "8", "9", "×"},
                {"4", "5", "6", "−"},
                {"1", "2", "3", "+"},
                {"0", " . ", "="}
        };

        // Row 0: AC, backspace, (divide) - place specially
        c.gridy = 0;
        addBtn(btnGrid, c, 0, "AC", e -> clearAll());
        addBtn(btnGrid, c, 1, "Back", e -> backspace());
        // place divide as wide button at col 2 with gridwidth = 2
        c.gridwidth = GridBagConstraints.REMAINDER;
        addBigOp(btnGrid, c, "÷", e -> operatorPressed("/"));
        c.gridwidth = 1;

        // Rows for digits and operators
        String[] row2 = {"7", "8", "9", "×"};
        String[] row3 = {"4", "5", "6", "−"};
        String[] row4 = {"1", "2", "3", "+"};

        addDigitRow(btnGrid, 1, row2);
        addDigitRow(btnGrid, 2, row3);
        addDigitRow(btnGrid, 3, row4);

        // Last row (0, ., =). 0 spans two columns
        c.gridy = 4;
        c.gridx = 0;
        c.gridwidth = 2;
        JButton btn0 = styledButton("0");
        btn0.addActionListener(e -> appendNumber("0"));
        btnGrid.add(btn0, c);

        c.gridx = 2;
        c.gridwidth = 1;
        addBtn(btnGrid, c, 2, ".", e -> appendDot());

        c.gridwidth = GridBagConstraints.REMAINDER;
        addBigEq(btnGrid, c, "=", e -> equalPressed());

        card.add(btnGrid, BorderLayout.CENTER);

        // Keyboard support
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                char ch = e.getKeyChar();
                if (Character.isDigit(ch)) appendNumber(String.valueOf(ch));
                else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') operatorPressed(String.valueOf(ch));
                else if (ch == '\n' || ch == '=') equalPressed();
                else if (ch == '\b') backspace();
                else if (ch == '.') appendDot();
            }
        });
        setFocusable(true);
    }

    private void addDigitRow(JPanel grid, int rowIndex, String[] values) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;
        c.gridy = rowIndex;
        for (int i = 0; i < values.length; i++) {
            c.gridx = i;
            String v = values[i];
            if (v.matches("\\d")) {
                JButton b = styledButton(v);
                b.addActionListener(e -> appendNumber(v));
                grid.add(b, c);
            } else { // operator
                JButton op = styledColorButton(v);
                op.addActionListener(e -> operatorPressed(mapSymbol(v)));
                grid.add(op, c);
            }
        }
    }

    private String mapSymbol(String v) {
        switch (v) {
            case "×": return "*";
            case "−": return "-";
            case "÷": return "/";
            default: return v;
        }
    }

    private void addBtn(JPanel grid, GridBagConstraints cTemplate, int col, String text, AbstractActionListener action) {
        GridBagConstraints c = (GridBagConstraints) cTemplate.clone();
        c.gridx = col;
        JButton b = styledButton(text);
        b.addActionListener(e -> action.actionPerformed(e));
        grid.add(b, c);
    }

    private void addBigOp(JPanel grid, GridBagConstraints cTemplate, String text, AbstractActionListener action) {
        GridBagConstraints c = (GridBagConstraints) cTemplate.clone();
        JButton b = styledColorButton(text);
        b.addActionListener(e -> action.actionPerformed(e));
        grid.add(b, c);
    }

    private void addBigEq(JPanel grid, GridBagConstraints cTemplate, String text, AbstractActionListener action) {
        GridBagConstraints c = (GridBagConstraints) cTemplate.clone();
        JButton b = styledPurpleButton(text);
        b.addActionListener(e -> action.actionPerformed(e));
        grid.add(b, c);
    }

    private JButton styledButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        b.setBorder(BorderFactory.createEmptyBorder());
        b.setBackground(new Color(245, 246, 248));
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setPreferredSize(new Dimension(72, 56));
        return b;
    }

    private JButton styledColorButton(String text) {
        JButton b = styledButton(text);
        b.setBackground(new Color(19, 139, 206));
        b.setForeground(Color.white);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        return b;
    }

    private JButton styledPurpleButton(String text) {
        JButton b = styledButton(text);
        b.setBackground(new Color(142, 72, 255));
        b.setForeground(Color.white);
        b.setFont(new Font("Segoe UI", Font.BOLD, 22));
        return b;
    }

    private void appendNumber(String s) {
        if (startNewNumber) {
            display.setText(s.equals("0") ? "0" : s);
            startNewNumber = s.equals("0");
            if (!s.equals("0")) startNewNumber = false;
        } else {
            if (display.getText().equals("0")) display.setText(s);
            else display.setText(display.getText() + s);
        }
    }

    private void appendDot() {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
            return;
        }
        if (!display.getText().contains(".")) display.setText(display.getText() + ".");
    }

    private void clearAll() {
        display.setText("0");
        operand = 0;
        currentOp = "";
        startNewNumber = true;
    }

    private void backspace() {
        String t = display.getText();
        if (t.length() <= 1) display.setText("0");
        else display.setText(t.substring(0, t.length() - 1));
    }

    private void operatorPressed(String op) {
        double current = Double.parseDouble(display.getText());
        if (!currentOp.isEmpty()) {
            operand = compute(operand, currentOp, current);
            display.setText(formatNumber(operand));
        } else {
            operand = current;
        }
        currentOp = op;
        startNewNumber = true;
    }

    private void equalPressed() {
        if (currentOp.isEmpty()) return;
        double current = Double.parseDouble(display.getText());
        operand = compute(operand, currentOp, current);
        display.setText(formatNumber(operand));
        currentOp = "";
        startNewNumber = true;
    }

    private double compute(double a, String op, double b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b == 0 ? Double.NaN : a / b;
            default: return b;
        }
    }

    private String formatNumber(double v) {
        if (Double.isNaN(v) || Double.isInfinite(v)) return "Error";
        if (Math.abs(v - Math.round(v)) < 1e-10) return String.valueOf(Math.round(v));
        return String.valueOf(v);
    }

    // Mini functional interface to avoid importing ActionListener directly everywhere
    private interface AbstractActionListener {
        void actionPerformed(ActionEvent e);
    }

    // ----- Custom UI components -----
    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color fill;

        RoundedPanel(int radius, Color fill) {
            this.radius = radius;
            this.fill = fill;
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class GradientPanel extends JPanel {
        private final Color c1, c2;

        GradientPanel(Color c1, Color c2) {
            this.c1 = c1;
            this.c2 = c2;
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        // Setup FlatLaf look and feel
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            // ignore, will use default
        }

        SwingUtilities.invokeLater(() -> {
            CalculatorApp app = new CalculatorApp();
            app.setVisible(true);
        });
    }
}
