import java.awt.*;
import java.awt.event.*;

public class TankClient extends Frame {
    int x = 50, y = 50;
    boolean left, up, right, down;

    public TankClient() {
        this.setTitle("TankWar v0.6 - Keyboard control");
        this.setSize(400, 300);
        this.setLocation(200, 200);
        this.setResizable(false);
        this.addWindowListener(new WindowAdapter() { public void windowClosing(WindowEvent e) { System.exit(0); }});
        this.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT: left=true; break;
                    case KeyEvent.VK_UP: up=true; break;
                    case KeyEvent.VK_RIGHT: right=true; break;
                    case KeyEvent.VK_DOWN: down=true; break;
                }
            }
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT: left=false; break;
                    case KeyEvent.VK_UP: up=false; break;
                    case KeyEvent.VK_RIGHT: right=false; break;
                    case KeyEvent.VK_DOWN: down=false; break;
                }
            }
        });

        new Thread(() -> {
            while (true) {
                if (left) x -= 5;
                if (right) x += 5;
                if (up) y -= 5;
                if (down) y += 5;
                repaint();
                try { Thread.sleep(50); } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    public void paint(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x,y,30,30);
    }

    public static void main(String[] args) {
        TankClient f = new TankClient();
        f.setVisible(true);
    }
}
