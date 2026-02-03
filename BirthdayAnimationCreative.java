import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.AffineTransformOp;
import java.util.*;

public class BirthdayAnimationCreative extends JPanel implements ActionListener {
    private final javax.swing.Timer timer;
    private final int fps = 60;
    private float textY, textScale = 1f;
    private float textDY = 1.5f, scaleDir = 0.005f;
    private final String message = "HAPPY BIRTHDAY DARSHITA!";
    private final Font titleFont = new Font("SansSerif", Font.BOLD, 50);
    private float hue = 0f;

    private final java.util.List<Balloon> balloons = new ArrayList<>();
    private final java.util.List<Confetti> confetti = new ArrayList<>();
    private final java.util.List<Star> stars = new ArrayList<>();
    private final java.util.List<Firework> fireworks = new ArrayList<>();
    private final Random rnd = new Random();

    public BirthdayAnimationCreative() {
        setPreferredSize(new Dimension(900, 520));
        setBackground(Color.BLACK);
        textY = getPreferredSize().height * 0.35f;

        for (int i = 0; i < 12; i++) balloons.add(randomBalloon());
        for (int i = 0; i < 80; i++) confetti.add(randomConfetti());
        for (int i = 0; i < 50; i++) stars.add(randomStar());

        timer = new javax.swing.Timer(1000 / fps, this);
        timer.start();

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                fireworks.add(new Firework(e.getX(), e.getY()));
            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth(), h = getHeight();

        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, w, h);

        for (Star s : stars) s.render(g2);
        for (Balloon b : balloons) b.render(g2);
        for (Confetti c : confetti) c.render(g2);
        for (Firework f : fireworks) f.render(g2);

        g2.setFont(titleFont.deriveFont(AffineTransform.getScaleInstance(textScale, textScale)));
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(message);

        Color textColor = Color.getHSBColor(hue % 1.0f, 0.85f, 1f);
        g2.setColor(Color.BLACK);
        g2.drawString(message, (w - textWidth) / 2 + 4, (int) textY + 4);
        g2.setColor(textColor);
        g2.drawString(message, (w - textWidth) / 2, (int) textY);

        g2.dispose();
    }

    public void actionPerformed(ActionEvent e) {
        hue += 0.005f;
        textY += textDY;
        textScale += scaleDir;
        if (textScale > 1.1 || textScale < 0.9) scaleDir = -scaleDir;
        if (textY > getHeight() * 0.5f || textY < getHeight() * 0.3f) textDY = -textDY;

        for (Balloon b : balloons) b.update(getHeight());
        for (Confetti c : confetti) c.update(getWidth(), getHeight());
        for (Star s : stars) s.update(getWidth(), getHeight());
        Iterator<Firework> it = fireworks.iterator();
        while (it.hasNext()) {
            Firework f = it.next();
            f.update();
            if (f.finished()) it.remove();
        }

        repaint();
    }

    private Balloon randomBalloon() {
        return new Balloon(rnd.nextInt(900), 520 + rnd.nextInt(300), new Color(rnd.nextFloat(), rnd.nextFloat(), rnd.nextFloat()));
    }

    private Confetti randomConfetti() {
        return new Confetti(rnd.nextInt(900), rnd.nextInt(520), (rnd.nextFloat()-0.5f)*2, (rnd.nextFloat()-0.5f)*2, 4+rnd.nextFloat()*6);
    }

    private Star randomStar() {
        return new Star(rnd.nextInt(900), rnd.nextInt(520), rnd.nextInt(2)+1);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Happy Birthday Darshita");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setResizable(false);
        f.add(new BirthdayAnimationCreative());
        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

class Balloon {
    float x, y, sway; Color color; float speed; Random rnd = new Random();
    Balloon(float x, float y, Color c){ this.x=x; this.y=y; this.color=c; speed=0.5f+rnd.nextFloat()*1.2f; sway=rnd.nextFloat()*2-1; }
    void update(int h){ y-=speed; x+=sway; if(y<-80){y=h+rnd.nextInt(200); x=rnd.nextInt(900);} if(x<0||x>860) sway=-sway; }
    void render(Graphics2D g2){ g2.setColor(color); g2.fill(new Ellipse2D.Float(x,y,40,50)); g2.setColor(Color.WHITE); g2.drawLine((int)(x+20),(int)(y+50),(int)(x+20),(int)(y+80)); }
}

class Confetti {
    float x,y,dx,dy,size; Color color; Random rnd=new Random();
    Confetti(float x,float y,float dx,float dy,float size){ this.x=x; this.y=y; this.dx=dx; this.dy=dy; this.size=size; this.color=new Color(rnd.nextFloat(),rnd.nextFloat(),rnd.nextFloat()); }
    void update(int w,int h){ x+=dx; y+=dy; dy+=0.05f; if(y>h){ y=rnd.nextInt(h/2); x=rnd.nextInt(w); dy=-rnd.nextFloat()*2; } }
    void render(Graphics2D g2){ g2.setColor(color); g2.fillRect((int)x,(int)y,(int)size,(int)size); }
}

class Star {
    float x,y; int size; float blink=0, blinkDir=0.05f; Star(float x,float y,int size){ this.x=x; this.y=y; this.size=size; }
    void update(int w,int h){ blink+=blinkDir; if(blink>1||blink<0) blinkDir=-blinkDir; }
    void render(Graphics2D g2){ g2.setColor(new Color(1f,1f,1f,(float)Math.abs(Math.sin(blink*Math.PI)))); g2.fillOval((int)x,(int)y,size,size); }
}

class Firework {
    float x, y; java.util.List<Particle> particles = new ArrayList<>();
    Random rnd=new Random(); boolean exploded=false;
    Firework(float x,float y){ this.x=x; this.y=y; exploded=false; for(int i=0;i<40;i++){ float angle=(float)(Math.random()*2*Math.PI); float speed=1+rnd.nextFloat()*4; particles.add(new Particle(x,y,(float)Math.cos(angle)*speed,(float)Math.sin(angle)*speed,new Color(rnd.nextFloat(),rnd.nextFloat(),rnd.nextFloat()))); } }
    void update(){ exploded=true; for(Particle p:particles){ p.x+=p.dx; p.y+=p.dy; p.dy+=0.05f; p.size*=0.96f; } }
    void render(Graphics2D g2){ for(Particle p:particles){ g2.setColor(p.color); g2.fillRect((int)p.x,(int)p.y,(int)p.size,(int)p.size); } }
    boolean finished(){ return exploded && particles.stream().allMatch(p->p.size<0.5f); }
}

class Particle {
    float x,y,dx,dy,size; Color color;
    Particle(float x,float y,float dx,float dy,Color color){ this.x=x; this.y=y; this.dx=dx; this.dy=dy; this.size=4; this.color=color; }
}
