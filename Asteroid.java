package asteroids;

import java.util.Random;

public class Asteroid extends Character {
    
    private double rotation;
    
    public Asteroid(double x, double y) {
        super(PolygonFactory.createPolygon(), x, y);
        
        Random rnd = new Random();
        super.getCharacter().setRotate(rnd.nextInt(360));
        
        int accelerationAmount = rnd.nextInt(10);
        for(int i=0; i<accelerationAmount; i++){
            super.accelerate();
        }
        
        this.rotation = 0.5-rnd.nextDouble();
    }
    
    @Override
    public void move(){
        super.move();
        super.getCharacter().setRotate(super.getCharacter().getRotate()+rotation);
    }

}
