import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TankClient extends Frame {
    public static final int GAME_WIDTH = 800;
    public static final int GAME_HEIGHT = 600;

    int x = 50, y = 50;
    Image offScreenImage = null;

    public TankClient() {
        this.setTitle("TankWar v0.5 - Refactor constants");
        this.setSize(GAME_WIDTH, GAME_HEIGHT);
        this.setLocation(200, 200);
        this.setResizable(false);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });

        new Thread(() -> {
            while (true) {
                x += 5;
                if (x > GAME_WIDTH) x = 0;
                repaint();
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    public void update(Graphics g) {
        if (offScreenImage == null) offScreenImage = this.createImage(GAME_WIDTH, GAME_HEIGHT);
        Graphics gOff = offScreenImage.getGraphics();
        Color c = gOff.getColor();
        gOff.setColor(Color.GREEN);
        gOff.fillRect(0,0,GAME_WIDTH,GAME_HEIGHT);
        gOff.setColor(c);
        paint(gOff);
        g.drawImage(offScreenImage, 0,0, null);
    }

    public void paint(Graphics g) {
        Color c = g.getColor();
        g.setColor(Color.RED);
        g.fillOval(x, y, 30, 30);
        g.setColor(c);
    }

    public static void main(String[] args) {
        TankClient f = new TankClient();
        f.setVisible(true);
    }
}
