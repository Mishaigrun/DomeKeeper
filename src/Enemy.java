import java.awt.*;

public class Enemy {
    double hpe=20000000;
    int hp=5;
    double x;
    double y;
    double vx;
    boolean attack=false;
    boolean go;
    boolean live=true;
    public void update() {
        x -= vx;
    }
    public Enemy (double x, double y, double vx){
        this.x=x;
        this.y=y;
        this.vx=vx;
    }
    public void paint(Graphics g){
        g.setColor(Color.BLACK);
        if (hpe>0) {
            g.drawOval((int) x, (int) y, 100, 100);
        }
        if (hp>0){
            g.setColor(Color.YELLOW);
            g.fillOval(650, 715, 500, 500);
            g.setColor(Color.BLACK);
            g.drawOval(650, 715, 500, 500);
        }else {
            live=false;
        }

    }
    public void damage(){
        hpe-=1;
    }
    public void antiupdate(){
        x+=vx;
    }
    public void move(){
        if (!attack&&x<=1202){
            attack=true;
            vx=vx*5;
        }
        if (attack){
            if(go){
                antiupdate();
            }else {
                update();
            }
            if (x<=1142){
                go=true;
                hp-=1;
            }
            if (x>=1202){
                go=false;
            }
        }else {
            update();
        }
    }
}
