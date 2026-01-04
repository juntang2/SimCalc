import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalcMenuBar {

    public static JMenuBar createMenuBar() {

        JMenuBar mb = new JMenuBar();
        JMenu x = new JMenu("Options");

        // Normal Menu Items
        JMenuItem mAbout = new JMenuItem("About");
        JMenuItem mHelp  = new JMenuItem("Help");

        // NEW: Checkbox Menu Item for Dark Mode
        // We set it to 'true' by default because the app starts in Dark Mode
        JCheckBoxMenuItem mDark = new JCheckBoxMenuItem("Dark Mode");
        mDark.setState(true);

        JMenuItem mExit  = new JMenuItem("Exit");

        // --- ACTIONS ---

        mAbout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ImageIcon icon = new ImageIcon("icon.png");

            if (icon.getIconWidth() > 0) {
                    Image img = icon.getImage();
                    Image newImg = img.getScaledInstance(250, 128, Image.SCALE_SMOOTH);
                    icon = new ImageIcon(newImg);
                }

            JLabel imageLabel = new JLabel(icon);
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JLabel textLabel = new JLabel("<html><center>"
            + "<h2>cubo tra test</h2>"
            + "<br>"
            + "<h2>bahaso programming klate tak dok ko <span style = 'font-size : 24px;'>\uD83D\uDDFF</span></h2>"
            + "</center></html>");

            textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            textLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.add(imageLabel);
            panel.add(Box.createRigidArea(new Dimension(0,10)));
            panel.add(textLabel);

                JOptionPane.showMessageDialog(null, panel, "About", JOptionPane.PLAIN_MESSAGE);
            }
        });

        mHelp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Keyboard Shortcuts:\n- Type numbers to enter\n- Enter for Equals\n- Esc for Clear", "Help", JOptionPane.QUESTION_MESSAGE);
            }
        });

        // NEW: Action for Dark Mode Toggle
        mDark.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Call the static method in SimCalc to switch colors
                SimCalc.toggleTheme();
            }
        });

        mExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // --- ADD ITEMS TO MENU ---
        x.add(mDark); // Put Dark Mode at the top for easy access
        x.addSeparator();
        x.add(mHelp);
        x.add(mAbout);
        x.addSeparator();
        x.add(mExit);

        mb.add(x);
        return mb;
    }
}