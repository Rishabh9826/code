import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PalindromeApp extends JFrame {

    private JTextField input;
    private JLabel result;

    public PalindromeApp() {
        setTitle("Palindrome Checker");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel lbl = new JLabel("Enter text or number:");
        input = new JTextField(15);
        JButton btn = new JButton("Check");
        result = new JLabel("");

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkPalindrome();
            }
        });

        add(lbl);
        add(input);
        add(btn);
        add(result);

        setVisible(true);
    }

    private void checkPalindrome() {
        String text = input.getText().trim();
        String reversed = new StringBuilder(text).reverse().toString();

        if (text.equalsIgnoreCase(reversed)) {
            result.setText("✅ " + text + " is a Palindrome!");
        } else {
            result.setText("❌ " + text + " is NOT a Palindrome.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PalindromeApp());
    }
}
