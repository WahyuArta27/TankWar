import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TankClient extends Frame {
    int x = 50, y = 50;
    public TankClient() {
        this.setTitle("TankWar v0.3 - Draw tank circle");
        this.setSize(400, 300);
        this.setLocation(200, 200);
        this.setResizable(false);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
    }

    public void paint(Graphics g) {
        Color c = g.getColor();
        g.setColor(Color.RED);
        g.fillOval(x, y, 30, 30); // tank represented by circle
        g.setColor(c);
    }

    public static void main(String[] args) {
        TankClient f = new TankClient();
        f.setVisible(true);
    }
}
