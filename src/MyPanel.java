import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class MyPanel extends JPanel implements  KeyEventDispatcher{
    Lazer lazer = new Lazer(900,965);
    Enemy enemy = new Enemy(1700,860,0.000002);
    boolean pressedA = false;
    boolean pressedD = false;
    boolean pressedSpace=false;
    public void moment() {
        if (pressedA) {
            lazer.update();
        }
        if (pressedD) {
            lazer.antiUpdate();
        }
        if (pressedSpace) {
            lazer.attack();

            double ex = enemy.x + 50;
            double ey = enemy.y + 50;
            double cosX = Math.cos(lazer.fee);
            double sinY = Math.sin(lazer.fee);

            double t = (ex - lazer.X1()) * cosX + (ey - lazer.Y1()) * sinY;
            if (0 <= t && t <= 2000) {
                double px = lazer.X1() + cosX * t;
                double py = lazer.Y1() + sinY * t;
                if (Math.hypot(ex - px, ey - py) <= 50) {
                    enemy.damage();
                }
            }
        } else {
            lazer.antiAttack();
        }
        enemy.move();
    }

    @Override
    public void paintComponent(Graphics g) {
        if (enemy.live){
            super.paintComponent(g);
            lazer.paint(g);
        }
        enemy.paint(g);
    }


    @Override
    public boolean dispatchKeyEvent(KeyEvent e) {
        if (e.getID() != KeyEvent.KEY_PRESSED && e.getID() != KeyEvent.KEY_RELEASED) {
            return false;
        }
        pressedA = e.getKeyCode() == KeyEvent.VK_A;
        pressedD = e.getKeyCode() == KeyEvent.VK_D;
        pressedSpace = e.getKeyCode() == KeyEvent.VK_SPACE;
        return false;
    }


}
