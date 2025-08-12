import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

public class TankClient extends Frame {

    public static final int GAME_WIDTH = 800;
    public static final int GAME_HEIGHT = 600;
    
    Tank myTank = new Tank(50, 50, true, this);
    Blood b = new Blood();
    List<Tank> tanks = new ArrayList<Tank>();
    Wall w1 = new Wall(250, 250, 250, 10, this);
    List<Missile> missiles = new ArrayList<Missile>();
    List<Explode> explodes = new ArrayList<Explode>();
    
    Image offScreenImage = null;
    
    public void paint(Graphics g) {
        // Informasi status permainan
        g.setColor(Color.BLACK);
        g.drawString("Missiles Count: " + missiles.size(), 10, 50);
        g.drawString("Explosions Count: " + explodes.size(), 10, 70);
        g.drawString("Enemy Tanks: " + tanks.size(), 10, 90);
        g.drawString("MyTank Blood: " + myTank.getLife(), 10, 110);
        
        // Gambar objek-objek game
        w1.draw(g);
        
        myTank.draw(g);
        b.draw(g);
        // Bonus blood, jika disentuh, darah akan penuh
        myTank.eat(b);
        myTank.collidesWithWall(w1);
        myTank.collidesWithTanks(tanks);
        
        // Gambar enemy tank
        for (Tank t : tanks) {
            t.draw(g);
            t.collidesWithWall(w1);
            t.collidesWithTanks(tanks);
        }
        
        // Gambar missile dan cek collision
        for (int i = 0; i < missiles.size(); i++) {
            Missile m = missiles.get(i);
            m.hitTanks(tanks);
            m.hitTank(myTank);
            m.hitWall(w1);
            m.draw(g);
        }
        
        // Gambar efek explosion
        for (int i = 0; i < explodes.size(); i++) {
            Explode e = explodes.get(i);
            e.draw(g);
        }
    }
    
    /**
     * Override update untuk mengimplementasikan double-buffering
     */
    public void update(Graphics g) {
        if (offScreenImage == null) {
            offScreenImage = this.createImage(GAME_WIDTH, GAME_HEIGHT);
        }
        Graphics gOffScreen = offScreenImage.getGraphics();
        Color c = gOffScreen.getColor();
        gOffScreen.setColor(Color.LIGHT_GRAY);
        gOffScreen.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
        gOffScreen.setColor(c);
        paint(gOffScreen);
        g.drawImage(offScreenImage, 0, 0, null);
    }
    
    /**
     * Metode untuk meluncurkan frame game
     */
    public void launchFrame() {
        // Tambahkan enemy tanks secara otomatis
        for (int i = 0; i < 10; i++) {
            tanks.add(new Tank(50 + 40 * (i + 1), 50, false, this));
        }
        
        setLocation(300, 100);
        setSize(GAME_WIDTH, GAME_HEIGHT);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        setResizable(false);
        setBackground(Color.LIGHT_GRAY);
        addKeyListener(new KeyMonitor());
        setVisible(true);
        
        // Gunakan thread dengan delay lebih cepat agar animasi lebih smooth (misal 30ms)
        new Thread(new PaintThread()).start();
    }
    
    public static void main(String[] args) {
        TankClient tc = new TankClient();
        tc.launchFrame();
    }
    
    private class PaintThread implements Runnable {
        public void run() {
            while (true) {
                repaint();
                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private class KeyMonitor extends KeyAdapter {
        public void keyPressed(KeyEvent e) {
            myTank.keyPressed(e);
        }
        public void keyReleased(KeyEvent e) {
            myTank.keyReleased(e);
        }
    }
}