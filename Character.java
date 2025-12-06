package asteroids;

import javafx.geometry.Point2D;
import javafx.scene.shape.Polygon;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

public abstract class Character {

    private Polygon character;
    private Point2D movement;

    public Character(Polygon polygon, double x, double y) {
        this.character = polygon;
        this.character.setTranslateX(x);
        this.character.setTranslateY(y);
        this.character.setFill(Color.WHITE);
        this.movement = new Point2D(0, 0);
    }

    public Polygon getCharacter() {
        return character;
    }

    public Point2D getMovement() {
        return movement;
    }

    public void setMovement(Point2D movement) {
        this.movement = movement;
    }

    public void turnLeft() {
        this.character.setRotate(this.character.getRotate() - 5);
    }

    public void turnRight() {
        this.character.setRotate(this.character.getRotate() + 5);
    }

    public Point2D getDirection() {
        double angle = Math.toRadians(this.character.getRotate());
        double directionX = Math.cos(angle);
        double directionY = Math.sin(angle);
        return new Point2D(directionX, directionY);
    }

    public void move() {
        this.character.setTranslateX(this.character.getTranslateX() + this.movement.getX());
        this.character.setTranslateY(this.character.getTranslateY() + this.movement.getY());

        if (this.character.getTranslateX() < 0) {
            this.character.setTranslateX(this.character.getTranslateX() + AsteroidsApplication.getScreenWidth());
        }

        if (this.character.getTranslateX() > AsteroidsApplication.getScreenWidth()) {
            this.character.setTranslateX(this.character.getTranslateX() % AsteroidsApplication.getScreenWidth());
        }

        if (this.character.getTranslateY() < 0) {
            this.character.setTranslateY(this.character.getTranslateY() + AsteroidsApplication.getScreenHeight());
        }

        if (this.character.getTranslateY() > AsteroidsApplication.getScreenHeight()) {
            this.character.setTranslateY(this.character.getTranslateY() % AsteroidsApplication.getScreenHeight());
        }
    }

    public void accelerate() {
        Point2D acceleration = getDirection().multiply(0.05);
        this.movement = this.movement.add(acceleration);
    }

    public void deccelerate() {
        this.movement = this.movement.multiply(0.95);
        if (this.movement.magnitude() < 0.01) {
            this.movement = new Point2D(0, 0);
        }
    }

    public boolean collide(Character other) {
        Shape collisionArea = Shape.intersect(this.character, other.getCharacter());
        return collisionArea.getBoundsInLocal().getWidth() != -1;
    }

    @Override
    public String toString() {
        return "X: " + character.getTranslateX() + " Y: " + character.getTranslateY();
    }

}
