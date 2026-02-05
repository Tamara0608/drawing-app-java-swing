package command;

import Geometry.Shape;
import model.DrawingModel;

public class BringToBackCmd implements Command{

	private DrawingModel model;
    private Shape shape;
    private int oldIndex;

    public BringToBackCmd(DrawingModel model, Shape shape) {
        this.model = model;
        this.shape = shape;
    }

    @Override
    public void execute() {
    	oldIndex = model.getShapes().indexOf(shape);
        if (oldIndex > 0) {
            model.getShapes().remove(shape);
            model.getShapes().add(0, shape); 
        }
    }

    @Override
    public void unexecute() {
        if (oldIndex > 0) {
            model.getShapes().remove(shape);
            model.getShapes().add(oldIndex, shape);
        }
    }
    @Override
    public String toString() {
        return "Brought to back (bottom): " + shape.toString();
    }
}