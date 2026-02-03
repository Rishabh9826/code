import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CuteLoveAnimation extends JPanel implements ActionListener {
    private int boyX = 50;   // starting X for boy
    private int girlX = 350; // starting X for girl
    private Timer timer;
    private boolean showHeart = false;

    public CuteLoveAnimation() {
        timer = new Timer(50, this); // 50ms refresh
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.PINK);

        Graphics2D g2 = (Graphics2D) g;

        // Draw Boy (circle face + smile)
        g2.setColor(Color.BLUE);
        g2.fillOval(boyX, 100, 60, 60); // face
        g2.setColor(Color.WHITE);
        g2.fillOval(boyX + 15, 120, 10, 10); // eye left
        g2.fillOval(boyX + 35, 120, 10, 10); // eye right
        g2.setColor(Color.BLACK);
        g2.drawArc(boyX + 15, 130, 30, 15, 180, 180); // smile

        // Draw Girl (circle face + bow)
        g2.setColor(Color.MAGENTA);
        g2.fillOval(girlX, 100, 60, 60); // face
        g2.setColor(Color.WHITE);
        g2.fillOval(girlX + 15, 120, 10, 10); // eye left
        g2.fillOval(girlX + 35, 120, 10, 10); // eye right
        g2.setColor(Color.BLACK);
        g2.drawArc(girlX + 15, 130, 30, 15, 180, 180); // smile
        g2.setColor(Color.RED);
        g2.fillOval(girlX + 25, 85, 10, 10); // bow left
        g2.fillOval(girlX + 35, 85, 10, 10); // bow right

        // Show Heart when they meet
        if (showHeart) {
            g2.setColor(Color.RED);
            int heartX = (boyX + girlX) / 2 + 30;
            int heartY = 100;
            g2.fillOval(heartX, heartY, 20, 20);
            g2.fillOval(heartX + 20, heartY, 20, 20);
            g2.fillPolygon(new int[]{heartX, heartX + 40, heartX + 20},
                           new int[]{heartY + 10, heartY + 10, heartY + 40}, 3);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (boyX + 60 < girlX) {
            boyX += 5;   // boy moves right
            girlX -= 5;  // girl moves left
        } else {
            showHeart = true; // show heart when they meet
            timer.stop();
        }
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Cute Love Animation 💖");
        CuteLoveAnimation panel = new CuteLoveAnimation();
        frame.add(panel);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
