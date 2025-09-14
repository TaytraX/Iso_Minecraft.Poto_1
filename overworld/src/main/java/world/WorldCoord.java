package world;

import org.joml.Vector3d;
import world.chunk.LocalBlockCoord;

public class WorldCoord extends Vector3d{;

    public WorldCoord(double x, double y, double z) {
        super(x, y, z);
    }

    public ChunkCoord getChunkCoord() {
        int chunkX = (int) Math.floor(this.x / LocalBlockCoord.CHUNK_SIZE);
        int chunkY = (int) Math.floor(this.y / LocalBlockCoord.CHUNK_SIZE);
        int chunkZ = (int) Math.floor(this.z / LocalBlockCoord.CHUNK_SIZE);
        return new ChunkCoord(chunkX, chunkY, chunkZ);
    }

    public WorldCoord() {
    }
}