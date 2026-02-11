package command;

import Geometry.Shape;
import model.DrawingModel;

public class BringToFrontCmd implements Command {
	
	    private DrawingModel model;
	    private Shape shape;
	    private int oldIndex;
	    private int newIndex;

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
	            newIndex = model.getShapes().indexOf(shape);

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
	        return "OP:BRING_TO_FRONT" +
	               " | TYPE:" + LogFmt.kind(shape) +
	               " | ID:" + LogFmt.id(shape) +
	               " | DATA:" + LogFmt.data(shape) +
	               " | FROM_INDEX:" + oldIndex +
	               " | TO_INDEX:" + newIndex +
	               " | DRAW:" + LogFmt.draw(shape);
	    }

}