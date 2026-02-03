import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoveGame extends JPanel implements ActionListener, KeyListener {
    private int boyX = 50, boyY = 150;
    private int girlX = 350, girlY = 150;
    private boolean inLove = false;
    private Timer timer;

    public LoveGame() {
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(20, this); // refresh every 20ms
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.WHITE);

        Graphics2D g2 = (Graphics2D) g;

        // Boy
        g2.setColor(Color.BLUE);
        g2.fillOval(boyX, boyY, 40, 40);

        // Girl
        g2.setColor(Color.PINK);
        g2.fillOval(girlX, girlY, 40, 40);

        // If in love, show heart
        if (inLove) {
            g2.setColor(Color.RED);
            g2.fillOval((boyX + girlX) / 2, boyY - 30, 20, 20);
            g2.fillOval((boyX + girlX) / 2 + 20, boyY - 30, 20, 20);
            g2.fillPolygon(new int[]{(boyX + girlX) / 2, (boyX + girlX) / 2 + 40, (boyX + girlX) / 2 + 20},
                           new int[]{boyY - 20, boyY - 20, boyY}, 3);

            g2.setFont(new Font("Serif", Font.BOLD, 20));
            g2.drawString("You found love! 💖", 150, 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Check collision
        if (new Rectangle(boyX, boyY, 40, 40).intersects(new Rectangle(girlX, girlY, 40, 40))) {
            inLove = true;
            timer.stop();
        }
        repaint();
    }

    // Key controls
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (!inLove) {
            if (key == KeyEvent.VK_LEFT) boyX -= 5;
            if (key == KeyEvent.VK_RIGHT) boyX += 5;
            if (key == KeyEvent.VK_UP) boyY -= 5;
            if (key == KeyEvent.VK_DOWN) boyY += 5;
        }
        repaint();
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Love Game 💕");
        LoveGame game = new LoveGame();
        frame.add(game);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
