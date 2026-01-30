package command;
import Geometry.Shape;
import model.DrawingModel;
import java.util.Collections;

public class ToFrontCmd implements Command {
	
	private DrawingModel model;
    private Shape shape;
    private int oldIndex;

    public ToFrontCmd(DrawingModel model, Shape shape) {
        this.model = model;
        this.shape = shape;
    }

    @Override
    public void execute() {
        oldIndex = model.getShapes().indexOf(shape);
        if (oldIndex < model.getShapes().size() - 1) {
         
            Collections.swap(model.getShapes(), oldIndex, oldIndex + 1);
        }
    }

    @Override
    public void unexecute() {
        int currentIndex = model.getShapes().indexOf(shape);
        if (currentIndex > 0) {
            Collections.swap(model.getShapes(), currentIndex, currentIndex - 1);
        }
    }

    @Override
    public String toString() {
        return "Moved to front (one step): " + shape.toString();
    }
}
