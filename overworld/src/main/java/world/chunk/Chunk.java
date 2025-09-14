package world.chunk;

import world.ChunkCoord;
import world.block.Block;
import world.block.Dearth;

import java.util.concurrent.ConcurrentHashMap;

public class Chunk extends ConcurrentHashMap<LocalBlockCoord, Block> {
    private final ChunkCoord position;

    public Chunk(ChunkCoord position) {
        this.position = position;
        generateBlocks();
    }

    private void generateBlocks() {
        // Exemple : générer quelques blocs dans ce chunk
        // Les coordonnées sont LOCALES au chunk (0-15 pour un chunk de 16x16x16)
        addBlock(0, 0, 0);
        addBlock(2, 0, 0);
    }

    // Ajouter un bloc au chunk (coordonnées locales)
    public void addBlock(int x, int y, int z) {
        LocalBlockCoord pos = new LocalBlockCoord((byte) x, (byte) y, (byte) z);
        put(pos, new Dearth(pos));
    }

    public ChunkCoord getPosition() {
        return position;
    }
}