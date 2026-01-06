package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Geometry.Shape;

public class DrawingModel {

    private final List<Shape> shapes = new ArrayList<>();
    private Shape selectedShape;

    public void add(Shape s) {
        shapes.add(s);
    }

    public void remove(Shape s) {
        shapes.remove(s);
    }

    public Shape get(int index) {
        return shapes.get(index);
    }

    public int size() {
        return shapes.size();
    }
    public List<Shape> getShapes() {
        return Collections.unmodifiableList(shapes);
    }

    public Shape getSelectedShape() {
        return selectedShape;
    }

    public void setSelectedShape(Shape selectedShape) {
        this.selectedShape = selectedShape;
    }

    public void clearSelection() {
        selectedShape = null;
    }
}
