import zero.Color;
import zero.GameApp;
import zero.Key;
import zero.ui.Button;
import zero.ui.Label;
import zero.ui.Row;
import zero.ImageRegion;

public class Main extends GameApp {
    private Player player;
    private Coin[] coins;
    private int points;
    private boolean won;
    private Label scoreLabel;
    private Label message;
    private ImageRegion lightImage;

    @Override public void settings() {
        padding(10);
        size(640, 800);
    }

    @Override public void setup() {
        scoreLabel = new Label("");
        message = new Label("");
        var restartButton = new Button("Restart");
        restartButton.onClick(() -> restart());
        var sheet = loadImage("/light.jpg");
        lightImage = imageRegion(sheet, 0, 0, 482, 360);
        controls(new Row(12, scoreLabel, message, restartButton));
        restart();
    }

    public void restart() {
        player = new Player(40, 180);
        coins = new Coin[] {
            new Coin(80, 180), new Coin(60, 450), new Coin(540, 300)
        };
        points = 0;
        won = false;
        scoreLabel.setText("Score: 0");
        message.setText("Find all " + coins.length + " flies.");
        showGame();
    }

    @Override public void update(double seconds) {
        if (won) return;
        int horizontal = 0;
        int vertical = 0;
        if (keyDown(Key.LEFT)) horizontal--;
        if (keyDown(Key.RIGHT)) horizontal++;
        if (keyDown(Key.UP)) vertical--;
        if (keyDown(Key.DOWN)) vertical++;
        player.update(horizontal, vertical, seconds, width(), height());

        for (Coin each : coins) {
            if (!each.isCollected() && each.touches(player)) {
                each.collect();
                points++;
                scoreLabel.setText("Flies: " + points);
            }
        }
        if (points == coins.length) {
            won = true;
            message.setText("You win! Choose Restart.");
        }
    }

    @Override public void draw() {
        background(Color.rgb(0, 0, 0));
        image(lightImage, 0, 0, width(), height());
        fill(Color.rgb(253, 253, 253));
        textSize(15);
        text("Use the Light to Find All the Flies!", 19, 30);
        for (Coin each : coins) each.draw(this);
        player.draw(this);
}

    public static void main(String[] args) { launch(args); }
}
