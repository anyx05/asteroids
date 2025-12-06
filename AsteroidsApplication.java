package asteroids;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.scene.text.Text;

public class AsteroidsApplication extends Application {

    private static Pane gamePane;

    public static double getScreenWidth() {
        return gamePane.getWidth();
    }

    public static double getScreenHeight() {
        return gamePane.getHeight();
    }

    @Override
    public void init() {
        gamePane = new Pane();
        gamePane.setStyle("-fx-background-color: black;");
        gamePane.setPrefSize(600, 400);
    }

    public void start(Stage window) {
        Text gameScore = new Text(10, 20, "Points: 0");
        gameScore.setStyle("-fx-fill: white;");
        Ship ship = new Ship(300, 200);
        gamePane.getChildren().addAll(gameScore, ship.getCharacter());

        AtomicInteger points = new AtomicInteger();

        List<Asteroid> asteroids = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Random rnd = new Random();
            Asteroid asteroid = new Asteroid(rnd.nextInt(200), rnd.nextInt(400));
            asteroids.add(asteroid);
        }
        asteroids.forEach(a -> gamePane.getChildren().add(a.getCharacter()));

        List<Projectile> projectiles = new ArrayList<>();

        Scene scene = new Scene(gamePane);
        Map<KeyCode, Boolean> pressedKeys = new HashMap<>();

        scene.setOnKeyPressed(e -> {
            pressedKeys.put(e.getCode(), Boolean.TRUE);
        });
        scene.setOnKeyReleased(e -> {
            pressedKeys.put(e.getCode(), Boolean.FALSE);
        });

        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (pressedKeys.getOrDefault(KeyCode.RIGHT, false)) {
                    ship.turnRight();
                }
                if (pressedKeys.getOrDefault(KeyCode.LEFT, false)) {
                    ship.turnLeft();
                }
                if (pressedKeys.getOrDefault(KeyCode.UP, false)) {
                    ship.accelerate();
                }
                if (pressedKeys.getOrDefault(KeyCode.DOWN, false)) {
                    ship.deccelerate();
                }
                if (pressedKeys.getOrDefault(KeyCode.SPACE, false) && (projectiles.size() < 5)) {
                    Projectile projectile = new Projectile(ship.getCharacter().getTranslateX(), ship.getCharacter().getTranslateY());
                    projectile.getCharacter().setRotate(ship.getCharacter().getRotate());
                    projectile.setMovement(projectile.getDirection().multiply(3));

                    projectiles.add(projectile);
                    gamePane.getChildren().add(projectile.getCharacter());
                }

                ship.move();
                for (Asteroid a : asteroids) {
                    a.move();
                    if (ship.collide(a)) {
                        stop();
                    }
                }

                List<Character[]> collisions = new ArrayList<>();
                for (Projectile p : projectiles) {
                    p.move();
                    for (Asteroid a : asteroids) {
                        if (p.collide(a)) {
                            gameScore.setText("Points: " + points.addAndGet(1000));
                            Character[] collision = {p, a};
                            collisions.add(collision);
                        }
                    }
                }
                for (Character[] c : collisions) {
                    gamePane.getChildren().removeAll(c[0].getCharacter(), c[1].getCharacter());
                    projectiles.remove(c[0]);
                    asteroids.remove(c[1]);
                }

                if (Math.random() < 0.005) {
                    Asteroid asteroid = new Asteroid(getScreenWidth(), getScreenHeight());
                    if (!asteroid.collide(ship)) {
                        asteroids.add(asteroid);
                        gamePane.getChildren().add(asteroid.getCharacter());
                    }
                }
            }
        }.start();

        window.setTitle("Asteroids!");
        window.setScene(scene);
        window.show();
    }

    public static void main(String[] args) {
        System.out.println("Hello, world!!");

        launch(AsteroidsApplication.class);
    }

    public static int partsCompleted() {
        // State how many parts you have completed using the return value of this method
        return 4;
    }

}
