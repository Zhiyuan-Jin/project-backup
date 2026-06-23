package pgdp.io;

import java.io.*;

public class PenguinRepository implements Repository<Penguin> {
    @Override
    public void save(Penguin p, String filename) {
        // TODO
        Path path=Path.of(filename);
    }

    @Override
    public Penguin load(String filename) {
        // TODO
        return null;
    }
}
