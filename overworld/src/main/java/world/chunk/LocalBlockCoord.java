package world.chunk;

public record LocalBlockCoord(Byte x, Byte y, Byte z) {
    public static int CHUNK_SIZE = 16;
    public LocalBlockCoord {
        if (x < 0 || x >= CHUNK_SIZE || y < 0 || y >= CHUNK_SIZE || z < 0 || z >= CHUNK_SIZE) {
            throw new IllegalArgumentException("Coordonnées locales hors limites: " + x + "," + y + "," + z);
        }
    }
}