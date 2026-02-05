package command;

import Geometry.Shape;
import model.DrawingModel;

public class BringToFrontCmd implements Command {
	
	    private DrawingModel model;
	    private Shape shape;
	    private int oldIndex;

	    public BringToFrontCmd(DrawingModel model, Shape shape) {
	        this.model = model;
	        this.shape = shape;
	    }

	    @Override
	    public void execute() {
	    	oldIndex = model.getShapes().indexOf(shape);
	        if (oldIndex < model.getShapes().size() - 1) {
	            model.getShapes().remove(shape);
	            model.getShapes().add(shape);
	        }
	    }

	    @Override
	    public void unexecute() {
	        if (oldIndex < model.getShapes().size()) {
	            model.getShapes().remove(shape);
	            model.getShapes().add(oldIndex, shape);
	        }
	    }

	    @Override
	    public String toString() {
	        return "Brought to front (top): " + shape.toString();
	    }
	}