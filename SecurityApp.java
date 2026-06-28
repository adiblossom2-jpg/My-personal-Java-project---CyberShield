import javax.swing.*;
import java.awt.*;

public class SecurityApp extends JFrame {
    public SecurityApp() {
        setTitle("CyberShield: Learn Internet Safety");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Security Tips", createTipsPanel());
        tabbedPane.addTab("Password Check", new PasswordCheckerProvider());
        tabbedPane.addTab("Awareness Quiz", new QuizPanel());
        add(tabbedPane);
    }

    private JPanel createTipsPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(240, 244, 248));

        JLabel title = new JLabel("Essential Digital Hygiene Pactices", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        String bulletPoints = "<html>"
                + "<body>"
                + "<h3>1. Think before you cick</h3>"
                + "<p> Hover over links to verify destinations before clicking. Phishing tricks look real!</p><br>"
                + "<h3>2. Use Multi-Factor Authentication (MFA)</h3>"
                + "<p>MFA adds a critical defense layer beyond just regular static passwords.</p><br>"
                + "<h3>3. Keep Systems Updated</h3>"
                + "<p> Software updates contain vital security patches that close architectural flaws.</p"
                + "</body>"
                + "</html>";

        JLabel contentLabel = new JLabel(bulletPoints);
        contentLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(contentLabel, BorderLayout.CENTER);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SecurityApp().setVisible(true);
        });
    }
}