import javax.swing.*;
import java.awt.*;

class BirdPanel extends JPanel implements Runnable {
    private int x = 0;   // bird's x-position
    private int y = 100; // bird's y-position
    private int dx = 5;  // step size

    public BirdPanel() {
        Thread t = new Thread(this);
        t.start(); // start bird animation in a separate thread
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // sky background
        setBackground(Color.CYAN);

        // draw the bird (a simple oval with wings)
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, 50, 30);  // body

        g.setColor(Color.ORANGE);
        g.fillPolygon(new int[]{x+45, x+60, x+45}, new int[]{y+10, y+15, y+20}, 3); // beak

        g.setColor(Color.BLACK);
        g.fillOval(x+10, y+8, 8, 8); // eye

        g.setColor(Color.GRAY);
        g.drawLine(x+15, y, x-10, y-20); // wing 1
        g.drawLine(x+35, y+30, x+60, y+50); // wing 2
    }

    @Override
    public void run() {
        while (true) {
            x += dx; // move bird
            if (x > getWidth()) { // reset when out of screen
                x = -50;
            }
            repaint();
            try {
                Thread.sleep(100); // control speed
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class BirdAnimation {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Bird Animation with Swing");
        BirdPanel birdPanel = new BirdPanel();
        frame.add(birdPanel);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
