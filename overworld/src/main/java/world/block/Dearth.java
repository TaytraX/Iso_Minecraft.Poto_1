package world.block;

import world.chunk.LocalBlockCoord;

public final class Dearth extends Block {
    private final LocalBlockCoord position;
    private BlockType type;

    public Dearth(LocalBlockCoord position, BlockType type) {
        super(position, type);
        this.position = position;
        this.type = type;
    }

    @Override
    public LocalBlockCoord getPosition() {
        return position;
    }

    @Override
    public BlockType getType() {
        return type;
    }

    @Override
    public String getTextureName() {
        return "deart";
    }
}