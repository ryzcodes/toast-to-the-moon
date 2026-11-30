import zero.Color;
import zero.GameApp;

public class Player {
    private double x;
    private double y;
    private final double size = 30;
    private final double speed = 600;

    public Player(double startX, double startY) {
        x = startX;
        y = startY;
    }

    public void update(int horizontal, int vertical, double seconds,
                       double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        y += vertical * speed * seconds;
        x = Math.max(0, Math.min(x, canvasWidth - size));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }

    public boolean touches(double coinX, double coinY, double coinSize) {
        return x + size >= coinX && x <= coinX + coinSize
                && y + size >= coinY && y <= coinY + coinSize;
    }
    
    public void draw(GameApp app) {
        app.fill(Color.rgb(255, 255, 255));
        app.rect(x, y, size, size);
    }
}