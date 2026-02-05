package command;

import Geometry.Shape;
import model.DrawingModel;

public class AddShapeCmd implements Command {
    
    private DrawingModel model;
    private Shape shape;

    
    public AddShapeCmd(DrawingModel model, Shape shape) {
        this.model = model;
        this.shape = shape;
    }

    @Override
    public void execute() {
        model.add(shape);
        
    }

    @Override
    public void unexecute() {
        
        model.remove(shape);
      
    }
    
    @Override
    public String toString() {
        return "Added: " + shape.toString();
    }
}

