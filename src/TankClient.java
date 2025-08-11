import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TankClient extends Frame {
    int x = 50, y = 50;
    public TankClient() {
        this.setTitle("TankWar - Move tank");
        this.setSize(400, 300);
        this.setLocation(200, 200);
        this.setResizable(false);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
        new Thread(new Runnable() {
            public void run() {
                while (true) {
                    x += 5;
                    repaint();
                    try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                }
            }
        }).start();
    }

    public void paint(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, 30, 30);
    }

    public static void main(String[] args) {
        TankClient f = new TankClient();
        f.setVisible(true);
    }
}
