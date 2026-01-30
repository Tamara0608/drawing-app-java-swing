package command;

import java.util.Collections;

import Geometry.Shape;
import model.DrawingModel;

public class ToBackCmd implements Command {
	
	private DrawingModel model;
    private Shape shape;
    private int oldIndex;

    public ToBackCmd(DrawingModel model, Shape shape) {
        this.model = model;
        this.shape = shape;
    }

    @Override
    public void execute() {
        oldIndex = model.getShapes().indexOf(shape);

        if (oldIndex > 0) {
            Collections.swap(model.getShapes(), oldIndex, oldIndex - 1);
        }
    }

    @Override
    public void unexecute() {
        int currentIndex = model.getShapes().indexOf(shape);
    
        if (currentIndex < model.getShapes().size() - 1) {
            Collections.swap(model.getShapes(), currentIndex, currentIndex + 1);
        }
    }

    @Override
    public String toString() {
        return "Moved to back (one step): " + shape.toString();
    }
}
