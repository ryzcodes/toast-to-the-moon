import zero.Color;
import zero.GameApp;

public class Fly {
    private final double x;
    private final double y;
    private final double size = 18;
    private boolean collected;

    public Fly(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public boolean isCollected() { return collected; }
    
    public boolean touches(Player player) { return player.touches(x, y, size); }

    public void collect() { collected = true; }

    public void draw(GameApp app) {
        if (collected) return;
        app.fill(Color.BLACK);
        app.rect(x, y, size, size);
    }
}