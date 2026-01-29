package command;

import Geometry.Shape;
import model.DrawingModel;

public class RemoveShapeCmd implements Command {
	
	private DrawingModel model;
    private Shape shape;

    public RemoveShapeCmd(DrawingModel model, Shape shape) {
        this.model = model;
        this.shape = shape;
    }

    @Override
    public void execute() {
        model.remove(shape);
    }

    @Override
    public void unexecute() {
        model.add(shape);
    }
    
    @Override
    public String toString() {
        return "Removed: " + shape.toString();
    }

}
