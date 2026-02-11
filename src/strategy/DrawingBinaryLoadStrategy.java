package strategy;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.List;

import Geometry.Shape;

public class DrawingBinaryLoadStrategy implements LoadStrategy<List<Shape>> {

    @Override
    @SuppressWarnings("unchecked")
    public List<Shape> load(File file) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            return (List<Shape>) obj;
        }
    }
}
