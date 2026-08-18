package tests;

public class BallTest {

    public int x, y, w, h;

    private int dirX, dirY;

    public static int worldW;
    public static int worldH;

    public static void setWorld(int w, int h) {
        worldW = w;
        worldH = h;
    }

    public BallTest(int x, int y, int w, int h, int dirX, int dirY) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.dirX = dirX;
        this.dirY = dirY;
    }

    public BallTest(int x, int y, int w, int h) {
        this(x, y, w, h, 10, 10);
    }

    public void move() {

        x += dirX;
        y += dirY;

        if (x < 0) {
            x = 0;
            dirX = -dirX;
        }

        if (x + w > worldW) {
            x = worldW - w;
            dirX = -dirX;
        }

        if (y < 0) {
            y = 0;
            dirY = -dirY;
        }

        if (y + h > worldH) {
            y = worldH - h;
            dirY = -dirY;
        }
    }
}