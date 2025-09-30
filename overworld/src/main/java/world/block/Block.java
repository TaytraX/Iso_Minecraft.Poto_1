package world.block;

import org.joml.Vector3f;
import world.chunk.LocalBlockCoord;

public abstract class Block {
    protected final MeshCube block;

    public Block(LocalBlockCoord position, BlockType type) {
        block = new MeshCube(position, type.getSize());
    }

    public abstract LocalBlockCoord getPosition() ;

    public MeshCube getBlock() { return block; }

    public abstract BlockType getType();

    public abstract String getTextureName();
}