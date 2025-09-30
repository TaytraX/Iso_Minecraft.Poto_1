package world.block;

import org.joml.Vector3f;

public enum BlockType {

    DALL(new Vector3f(1.0f, 0.5f, 1.0f)),
    BLOCK(new Vector3f(1));

    private final Vector3f size;

    BlockType(Vector3f size) {
        this.size = size;
    }

    public Vector3f getSize() {
        return size;
    }
}