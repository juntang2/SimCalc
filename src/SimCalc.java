import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

class SimCalc extends JFrame implements ActionListener, KeyListener {

    static JFrame f;
    static JTextField tf;
    static JPanel p; // Made static so we can access it to change colors
    String s0, s1, s2;

    // We track the current state
    static boolean isDarkMode = true;

    SimCalc() {
        s0 = s1 = s2 = "";
    }

    public static void main(String[] args) {
        f = new JFrame("SimpCalc");

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        JMenuBar myMenu = CalcMenuBar.createMenuBar();
        f.setJMenuBar(myMenu);

        SimCalc c = new SimCalc();

        // --- SETUP TEXT FIELD ---
        tf = new JTextField(16);
        tf.setEditable(false);
        tf.setFont(new Font("Arial", Font.BOLD, 30));
        tf.setHorizontalAlignment(JTextField.RIGHT);
        tf.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        tf.setFocusable(false);

        // --- CREATE BUTTONS ---
        JButton b0, b1, b2, b3, b4, b5, b6, b7, b8, b9;
        JButton ba, bs, bd, bm, be, beq, beq1;

        b0 = new JButton("0"); b1 = new JButton("1"); b2 = new JButton("2");
        b3 = new JButton("3"); b4 = new JButton("4"); b5 = new JButton("5");
        b6 = new JButton("6"); b7 = new JButton("7"); b8 = new JButton("8");
        b9 = new JButton("9");

        beq1 = new JButton("="); beq = new JButton("C");
        ba = new JButton("+"); bs = new JButton("-");
        bd = new JButton("/"); bm = new JButton("*");
        be = new JButton(".");

        // --- LAYOUT ---
        p = new JPanel(new GridLayout(5, 4, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add Listeners
        b0.addActionListener(c); b1.addActionListener(c); b2.addActionListener(c);
        b3.addActionListener(c); b4.addActionListener(c); b5.addActionListener(c);
        b6.addActionListener(c); b7.addActionListener(c); b8.addActionListener(c);
        b9.addActionListener(c); ba.addActionListener(c); bs.addActionListener(c);
        bd.addActionListener(c); bm.addActionListener(c); be.addActionListener(c);
        beq.addActionListener(c); beq1.addActionListener(c);

        // Add to Panel
        p.add(beq); p.add(bd); p.add(bm); p.add(bs);
        p.add(b7); p.add(b8); p.add(b9); p.add(ba);
        p.add(b4); p.add(b5); p.add(b6); p.add(beq1);
        p.add(b1); p.add(b2); p.add(b3); p.add(be);
        p.add(b0);

        f.setLayout(new BorderLayout());
        f.add(tf, BorderLayout.NORTH);
        f.add(p, BorderLayout.CENTER);

        f.setSize(400, 600);
        f.setLocationRelativeTo(null);
        f.addKeyListener(c);
        f.setFocusable(true);
        f.requestFocus();

        // Apply the initial Dark Mode colors
        applyTheme();

        f.setVisible(true);
    }

    // --- NEW: THEME SWITCHING LOGIC ---

    public static void toggleTheme() {
        isDarkMode = !isDarkMode; // Flip the switch (true -> false)
        applyTheme();             // Re-color everything
    }

    public static void applyTheme() {
        // 1. Define the colors based on the mode
        Color colorBg, colorBtn, colorTxt, colorOp;

        if (isDarkMode) {
            colorBg = new Color(30, 30, 30);
            colorBtn = new Color(60, 60, 60);
            colorTxt = Color.WHITE;
            colorOp = new Color(255, 140, 0);
        } else {
            // Light Mode Colors
            colorBg = new Color(240, 240, 240); // Light Gray
            colorBtn = new Color(255, 255, 255); // White
            colorTxt = Color.BLACK;
            colorOp = new Color(255, 165, 0);   // Bright Orange
        }

        // 2. Apply to Backgrounds
        p.setBackground(colorBg);
        tf.setBackground(colorBg);
        tf.setForeground(colorTxt);

        // 3. Loop through every button in the panel and update it
        Component[] components = p.getComponents();
        for (Component c : components) {
            if (c instanceof JButton) {
                JButton btn = (JButton) c;
                btn.setFont(new Font("Arial", Font.BOLD, 22));
                btn.setFocusable(false);
                btn.setBorder(BorderFactory.createLineBorder(colorBg, 2));

                // Check if it's an operator or a number to pick the right color
                String text = btn.getText();
                if ("0123456789.".contains(text)) {
                    btn.setBackground(colorBtn);
                    btn.setForeground(colorTxt);
                } else {
                    btn.setBackground(colorOp);
                    btn.setForeground(isDarkMode ? Color.BLACK : Color.WHITE);
                }
            }
        }
    }

    // --- REST OF THE CALCULATOR LOGIC (SAME AS BEFORE) ---

    public static String formatResult(double d) {
        if (d == (long) d) return String.format("%d", (long) d);
        else return String.format("%s", d);
    }

    public void calculate(String s) {
        if ((s.charAt(0) >= '0' && s.charAt(0) <= '9') || s.charAt(0) == '.') {
            if (!s1.equals("")) s2 = s2 + s;
            else s0 = s0 + s;
            tf.setText(s0 + s1 + s2);
        }
        else if (s.charAt(0) == 'C') {
            s0 = s1 = s2 = "";
            tf.setText("");
        }
        else if (s.charAt(0) == '=') {
            if(s0.equals("") || s1.equals("") || s2.equals("")) return;
            double te = 0;
            if (s1.equals("+")) te = (Double.parseDouble(s0) + Double.parseDouble(s2));
            else if (s1.equals("-")) te = (Double.parseDouble(s0) - Double.parseDouble(s2));
            else if (s1.equals("/")) te = (Double.parseDouble(s0) / Double.parseDouble(s2));
            else if (s1.equals("*")) te = (Double.parseDouble(s0) * Double.parseDouble(s2));
            String result = formatResult(te);
            tf.setText(s0 + s1 + s2 + "=" + result);
            s0 = result;
            s1 = s2 = "";
        }
        else {
            if (s1.equals("") || s2.equals("")) s1 = s;
            else {
                double te = 0;
                if (s1.equals("+")) te = (Double.parseDouble(s0) + Double.parseDouble(s2));
                else if (s1.equals("-")) te = (Double.parseDouble(s0) - Double.parseDouble(s2));
                else if (s1.equals("/")) te = (Double.parseDouble(s0) / Double.parseDouble(s2));
                else if (s1.equals("*")) te = (Double.parseDouble(s0) * Double.parseDouble(s2));
                String result = formatResult(te);
                s0 = result;
                s1 = s;
                s2 = "";
            }
            tf.setText(s0 + s1 + s2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) { calculate(e.getActionCommand()); }

    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        if (Character.isDigit(c) || c == '.' || c == '+' || c == '-' || c == '*' || c == '/') {
            calculate(String.valueOf(c));
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_ENTER) calculate("=");
        else if (code == KeyEvent.VK_ESCAPE || code == KeyEvent.VK_BACK_SPACE) calculate("C");
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}