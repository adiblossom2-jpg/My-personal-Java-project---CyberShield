import javax.swing.*;
import java.awt.*;
public class PasswordCheckerProvider extends JPanel{

public PasswordCheckerProvider() {
    this.setLayout(new BorderLayout(15, 15));
    this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
JLabel label = new JLabel("Enter a password to test its strength:");
JTextField passwordField = new JTextField(20);
JButton checkButton = new JButton("Check Strength");
JTextArea displayArea = new JTextArea(5, 20);
displayArea.setEditable(false);

JPanel inputPanel = new JPanel(new FlowLayout());
inputPanel.add(label);
inputPanel.add(passwordField);

this.add(inputPanel, BorderLayout.NORTH);
this.add(checkButton, BorderLayout.CENTER);
this.add(new JScrollPane(displayArea), BorderLayout.SOUTH);

checkButton.addActionListener(e -> {
String password = passwordField.getText();
String feedback = evaluatePassword(password);
displayArea.setText(feedback);
});
}

    public static String evaluatePassword(String password){
        if (password == null||password.isEmpty()){
            return "Please enter a password.";
        }
        int score = 0;
        StringBuilder feedback = new StringBuilder();
        if (password.length() >= 8){
            score++;
        } else {
            feedback.append(".Too short (Aim for 8+ characters).\n");
        }
        if (password.matches(".*[A-Z].*") && password.matches(".*[a-z].*")){
            score++;
        } else {
            feedback.append(".Mix uppercase and lowercase letters.\n");
        }
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")){
            score++;
        } else {
            feedback.append(". Include a special character (!@#$).\n");
        }
        String strength;
        if (score <= 1){
            strength = "WEAK PASSWORD!";
        } else if (score <= 3){
            strength = "MODERATE";
        } else {
            return "STRONG PASSWORD! Great job.";
        }
        return "Strength: " + strength + "\n\nSuggestions:\n" + feedback.toString();
           
    }
}