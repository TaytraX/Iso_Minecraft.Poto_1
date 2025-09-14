package world;

import org.joml.Vector3f;
import world.chunk.Chunk;
import world.chunk.LocalBlockCoord;

import java.util.concurrent.ConcurrentHashMap;

import static world.chunk.LocalBlockCoord.CHUNK_SIZE;

public class WorldManager {
    public static ConcurrentHashMap<ChunkCoord, Chunk> chunks = new ConcurrentHashMap<>();

    public WorldManager() {
        generateChunk();
    }

    private void generateChunk() {
        // Exemple : générer quelques blocs dans ce chunk
        // Les coordonnées sont LOCALES au chunk (0-31 pour un chunk de 16x16x16)
        addChunk(0, 0, 0);
        addChunk(1, 0, 0);
    }

    public ConcurrentHashMap<ChunkCoord, Chunk> getLoadedChunk() {
        return chunks;
    }

    public Chunk getChunk(int localX, int localY, int localZ) {
        return chunks.get(new ChunkCoord(localX, localY, localZ));
    }

    public void addChunk(int x, int y, int z) {
        ChunkCoord coord = new ChunkCoord(x, y, z);
        chunks.put(coord, new Chunk(coord));
    }

    public Vector3f getWorldPosition(ChunkCoord position, LocalBlockCoord localPos) {
        return new Vector3f(
                position.x() * CHUNK_SIZE + localPos.x(),
                position.y() * CHUNK_SIZE + localPos.y(),
                position.z() * CHUNK_SIZE + localPos.z()
        );
    }
}