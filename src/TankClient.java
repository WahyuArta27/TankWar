import java.awt.*;
import java.awt.event.*;

public class TankClient extends Frame {
    Tank myTank;
    public TankClient() {
        this.setTitle("TankWar v0.8 - 8 directions");
        this.setSize(400,300);
        this.setLocation(200,200);
        this.addWindowListener(new WindowAdapter(){ public void windowClosing(WindowEvent e){ System.exit(0);} });
        myTank = new Tank(100,100);
        this.addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent e){ myTank.keyPressed(e); }
            public void keyReleased(KeyEvent e){ myTank.keyReleased(e); }
        });
        new Thread(() -> { while(true) { repaint(); try { Thread.sleep(50);} catch(Exception ex){} } }).start();
    }
    public void paint(Graphics g) { myTank.draw(g); }
    public static void main(String[] args) {
        TankClient f = new TankClient();
        f.setVisible(true);
    }
}
