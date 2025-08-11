import java.awt.*;
import java.awt.event.*;

public class TankClient extends Frame {
    Tank myTank;
    public TankClient() {
        this.setTitle("TankWar v0.7 - Tank class");
        this.setSize(400,300);
        this.setLocation(200,200);
        this.addWindowListener(new WindowAdapter(){ public void windowClosing(WindowEvent e){ System.exit(0);} });
        myTank = new Tank(100,100);
    }
    public void paint(Graphics g) { myTank.draw(g); }
    public static void main(String[] args) {
        TankClient f = new TankClient();
        f.setVisible(true);
    }
}