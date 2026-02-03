import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RomanticProposal extends JFrame {
    JButton yesBtn, noBtn;
    JLabel message;

    public RomanticProposal() {
        setTitle("Proposal App 💍💕");
        setSize(500, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

       
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setBackground(new Color(255, 228, 240)); 

                
                g.setColor(Color.RED);
                g.fillOval(150, 50, 80, 80);
                g.fillOval(230, 50, 80, 80);
                g.fillPolygon(new int[]{150, 310, 230}, new int[]{90, 90, 250}, 3);
            }
        };
        panel.setBounds(0, 0, 500, 400);
        panel.setLayout(null);
        add(panel);

       
        message = new JLabel("Will you marry me? 💍", SwingConstants.CENTER);
        message.setFont(new Font("Serif", Font.BOLD, 26));
        message.setForeground(Color.MAGENTA.darker());
        message.setBounds(80, 20, 350, 40);
        panel.add(message);

        // YES button
        yesBtn = new JButton("Yes 💖");
        yesBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        yesBtn.setBackground(new Color(255, 105, 180));
        yesBtn.setForeground(Color.WHITE);
        yesBtn.setBounds(120, 250, 100, 50);
        panel.add(yesBtn);

        // NO button
        noBtn = new JButton("No 🙅");
        noBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        noBtn.setBackground(Color.GRAY);
        noBtn.setForeground(Color.WHITE);
        noBtn.setBounds(260, 250, 100, 50);
        panel.add(noBtn);

        // YES action
        yesBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Yay! 💕 She said YES! 🎉💍\nLove is in the air ❤️",
                    "Happily Ever After",
                    JOptionPane.PLAIN_MESSAGE,
                    new ImageIcon(new ImageIcon(
                            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4f/Love_Heart_symbol.svg/768px-Love_Heart_symbol.svg.png"
                    ).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH)));
        });

        // NO action – button runs away
        noBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                int x = (int) (Math.random() * 350);
                int y = (int) (Math.random() * 200 + 100);
                noBtn.setLocation(x, y);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RomanticProposal().setVisible(true));
    }
}
