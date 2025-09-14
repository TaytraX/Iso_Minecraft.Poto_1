package entities;

import world.WorldCoord;

public class Player extends Entity {
    private double life = 100;
    public Player(WorldCoord position, State state) {
        super(position, state);
    }

    public double getLife() {
        return life;
    }

    public void setLife(double life) {
        this.life = life;
    }

    @Override
    public void takeDamage(double damage) {
        setLife(getLife() - damage);
    }

    @Override
    public boolean isAlive() {
        return !(getLife() >= 0);
    }

    @Override
    public void setPosition(WorldCoord position) {

    }

    @Override
    public dimension getDimension() {
        return null;
    }
}