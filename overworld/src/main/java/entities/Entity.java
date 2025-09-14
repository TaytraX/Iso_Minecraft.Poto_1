package entities;

import world.WorldCoord;

public abstract class Entity {
    record State(
            int ID,
            double resistance,
            float strong,
            float agility,
            float speed
    ){}
    private WorldCoord position;
    private final State state;
    protected enum dimension {
        NETHER, OVERWORLD, END
    }

    protected Entity(WorldCoord position, State state) {
        this.position = position;
        this.state = state;
    }

    abstract void takeDamage(double damage);

    abstract boolean isAlive();

    protected State getState() {
        return state;
    }

    abstract void setPosition(WorldCoord position);

    abstract dimension getDimension();

    protected final dimension getOrigineDimension() {
        return dimension.OVERWORLD;
    }

    WorldCoord getPosition() {
        return position;
    }
}