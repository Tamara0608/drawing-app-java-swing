package model;

import java.util.ArrayList;
import java.util.List;

import Geometry.Shape;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
public class DrawingModel {

    private final List<Shape> shapes = new ArrayList<>();
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener l) {
        pcs.addPropertyChangeListener(l);
    }

    public void removePropertyChangeListener(PropertyChangeListener l) {
        pcs.removePropertyChangeListener(l);
    }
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
        return shapes;
    }
    
    public void notifyObservers() {
    	
    	pcs.firePropertyChange("selectionCount", null, getSelectedCount());
    }

    public Shape getSingleSelected() {
        Shape selected = null;
        
        for (int i = 0; i < shapes.size(); i++) {
            Shape s = shapes.get(i);
            if (s.isSelected()) {
                if (selected != null) {
                    return null; 
                }
                selected = s;
            }
        }
        return selected;
    }
    
    public int indexOf(Shape s) {
        return shapes.indexOf(s);
    }
    
    public int getSelectedCount() {
        int count = 0;
        for (int i = 0; i < shapes.size(); i++) {
            Shape s = shapes.get(i);
            if (s.isSelected()) {
                count++;
            }
        }
        return count;
    }
}
