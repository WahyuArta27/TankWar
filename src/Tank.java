import java.awt.*;
import java.awt.event.KeyEvent;

public class Tank{
    int x, y;
    enum Direction { L, LU, U, RU, R, RD, D, LD, STOP }
    private Direction dir = Direction.STOP;
    boolean bL, bU, bR, bD;
    public static final int SPEED = 5;
    public Tank(int x, int y) { this.x = x; this.y = y; }

    public void draw(Graphics g) {
        if (dir != Direction.STOP) {
            switch (dir) {
                case L: x -= SPEED; break;
                case LU: x -= SPEED; y -= SPEED; break;
                case U: y -= SPEED; break;
                case RU: x += SPEED; y -= SPEED; break;
                case R: x += SPEED; break;
                case RD: x += SPEED; y += SPEED; break;
                case D: y += SPEED; break;
                case LD: x -= SPEED; y += SPEED; break;
                default: break;
            }
        }
        g.setColor(Color.RED);
        g.fillOval(x,y,30,30);
    }

    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_LEFT: bL = true; break;
            case KeyEvent.VK_UP: bU = true; break;
            case KeyEvent.VK_RIGHT: bR = true; break;
            case KeyEvent.VK_DOWN: bD = true; break;
        }
        locateDirection();
    }
    public void keyReleased(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_LEFT: bL = false; break;
            case KeyEvent.VK_UP: bU = false; break;
            case KeyEvent.VK_RIGHT: bR = false; break;
            case KeyEvent.VK_DOWN: bD = false; break;
        }
        locateDirection();
    }
    private void locateDirection() {
        if (bL && !bU && !bR && !bD) dir = Direction.L;
        else if (bL && bU && !bR && !bD) dir = Direction.LU;
        else if (!bL && bU && !bR && !bD) dir = Direction.U;
        else if (!bL && bU && bR && !bD) dir = Direction.RU;
        else if (!bL && !bU && bR && !bD) dir = Direction.R;
        else if (!bL && !bU && bR && bD) dir = Direction.RD;
        else if (!bL && !bU && !bR && bD) dir = Direction.D;
        else if (bL && !bU && !bR && bD) dir = Direction.LD;
        else if (!bL && !bU && !bR && !bD) dir = Direction.STOP;
    }
}