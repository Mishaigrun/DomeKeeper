import java.awt.*;

public class Lazer {
    static final int R = 250;
    boolean fire = false;
    double cx, cy;
    double fee;
    double omega = -0.00000004;

    public Lazer(double cx, double cy) {
        this.cx = cx;
        this.cy = cy;
    }
    double X1() {
        return cx + R * Math.cos(fee);

    }
    double Y1() {
        return cy + R * Math.sin(fee);
    }
    public void update() {
        fee += omega;
    }
    public void antiUpdate() {
        fee -= omega;
    }
    public int getX() {
        return (int) Math.round(cx + R * Math.cos(fee)) - 25;
    }

    public int getY() {
        return (int) Math.round(cy + R * Math.sin(fee)) - 25;
    }
    public void attack() {
        fire = true;
    }

    public void antiAttack() {
        fire = false;
    }

    public void paint(Graphics g) {
        if (fire) {
            g.setColor(Color.RED);
            g.drawLine((int) Math.round(X1()), (int) Math.round(Y1()),(int) Math.round(cx + (R + 2000) * Math.cos(fee)), (int) Math.round(cy + (R + 2000) * Math.sin(fee)));
        }
        g.setColor(Color.BLACK);
        g.fillOval(getX(), getY(), 50, 50);
    }
}
