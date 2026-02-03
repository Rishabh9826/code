import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class BestProposalApp extends JFrame {
    JButton yesBtn, noBtn;
    JLabel message;
    Random rand = new Random();

    public BestProposalApp() {
        setTitle("Proposal App 💕");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Custom panel with floating hearts
        JPanel panel = new JPanel() {
            int[] x = new int[20];
            int[] y = new int[20];

            {
                for (int i = 0; i < x.length; i++) {
                    x[i] = rand.nextInt(600);
                    y[i] = rand.nextInt(500);
                }

                // Timer to animate hearts
                Timer t = new Timer(100, e -> {
                    for (int i = 0; i < y.length; i++) {
                        y[i] -= 5;
                        if (y[i] < 0) {
                            y[i] = 500;
                            x[i] = rand.nextInt(600);
                        }
                    }
                    repaint();
                });
                t.start();
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setBackground(new Color(255, 228, 240));

                // floating hearts
                g.setColor(Color.RED);
                for (int i = 0; i < x.length; i++) {
                    g.fillOval(x[i], y[i], 15, 15);
                    g.fillOval(x[i] + 10, y[i], 15, 15);
                    g.fillPolygon(new int[]{x[i], x[i] + 25, x[i] + 12},
                                  new int[]{y[i] + 10, y[i] + 10, y[i] + 30}, 3);
                }
            }
        };
        panel.setLayout(null);
        add(panel);

        // Big proposal message
        message = new JLabel("Will you marry me? 💍", SwingConstants.CENTER);
        message.setFont(new Font("Serif", Font.BOLD, 32));
        message.setForeground(Color.MAGENTA.darker());
        message.setBounds(100, 50, 400, 50);
        panel.add(message);

        // YES button
        yesBtn = new JButton("Yes 💖");
        yesBtn.setFont(new Font("SansSerif", Font.BOLD, 22));
        yesBtn.setBackground(new Color(255, 105, 180));
        yesBtn.setForeground(Color.WHITE);
        yesBtn.setBounds(150, 300, 120, 50);
        panel.add(yesBtn);

        // NO button
        noBtn = new JButton("No 🙅");
        noBtn.setFont(new Font("SansSerif", Font.BOLD, 22));
        noBtn.setBackground(Color.GRAY);
        noBtn.setForeground(Color.WHITE);
        noBtn.setBounds(320, 300, 120, 50);
        panel.add(noBtn);

        // YES action
        yesBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Yay! 💕 She said YES! 🎉💍\nLove Forever ❤️",
                    "Happily Ever After",
                    JOptionPane.INFORMATION_MESSAGE,
                    new ImageIcon(new ImageIcon(
                            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4f/Love_Heart_symbol.svg/768px-Love_Heart_symbol.svg.png"
                    ).getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)));
        });

        // NO button runs away
        noBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                int x = rand.nextInt(400);
                int y = rand.nextInt(300) + 100;
                noBtn.setLocation(x, y);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BestProposalApp().setVisible(true));
    }
}
