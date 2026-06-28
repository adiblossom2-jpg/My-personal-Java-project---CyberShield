import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QuizPanel extends JPanel {
    private String[] questions = {
            "1. A strange email asks you to click a link to verify your bank account. What do you do?",
            "2. What makes a password truly secure?",
            "3. Is it safe to do online banking using public Wi-Fi?"
    };
    private String[][] options = {
        {"Click it immediately", "Delete the email and contact your bank directly", "Forward it to friends"},
        {"Your birthdate", "A mix of letters, numbers, and symbols", "The word 'password123'"},
        {"Yes, public Wi-Fi is safe", "Only if you use a VPN", "No, never use public Wi-Fi without security"}
    };
    private int[] correctAnswers = { 1, 1, 2 };
    private int currentQuestionIndex = 0;

    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup buttonGroup;
    private JButton submitButton;
    private JLabel feedbackLabel;

    public QuizPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 247, 250));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        optionsPanel.setOpaque(false);
        optionButtons = new JRadioButton[3];
        buttonGroup = new ButtonGroup();

        for (int i = 0; i < 3; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 13));
            optionButtons[i].setOpaque(false);
            buttonGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        add(optionsPanel, BorderLayout.CENTER);

        JPanel bottomPanel= new JPanel (new GridLayout(2,1,5,5));
        bottomPanel.setOpaque(false);

        submitButton = new JButton("Submit Answer");
        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.ITALIC,13));

        bottomPanel.add(submitButton);
        bottomPanel.add(feedbackLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                handleSubmission();
            }
        });
        loadQuestion();
    }
    private void loadQuestion(){
        if (currentQuestionIndex < questions.length){
            buttonGroup.clearSelection();
            feedbackLabel.setText("");
            submitButton.setText("Submit Answer");

            questionLabel.setText(questions[currentQuestionIndex]);
            for (int i =0; i < 3; i++){
                optionButtons[i].setText(options[currentQuestionIndex][i]);
            }
            } else {
                questionLabel.setText("Quiz Completed! You are more cyber-aware now.");
                for (JRadioButton btn : optionButtons){
                    btn.setVisible(false);
                }
                submitButton.setVisible(false);
            }
        }
        
    private void handleSubmission(){
        if (submitButton.getText().equals("Next Question")){
            currentQuestionIndex++;
            loadQuestion();
            return;
        }
        int selectedAnswer = -1;
        for (int i = 0; i < 3; i++){
            if (optionButtons[i].isSelected()){
                selectedAnswer = i;
                break;
            }
        }
        if (selectedAnswer == -1){
            feedbackLabel.setText("Please select an answer first!");
            return;
        } 
        if (selectedAnswer == correctAnswers[currentQuestionIndex]){
            feedbackLabel.setText("<html><font color= 'green'> Correct! Well done.</font><html>");
        }else{
            feedbackLabel.setText("<html><font color= 'red'> Incorrect. Stay vigilant!</font><html>");
        }
        submitButton.setText("Next Question");

    }
    }
    
