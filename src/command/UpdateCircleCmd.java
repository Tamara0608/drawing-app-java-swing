package command;

import Geometry.Circle;


public class UpdateCircleCmd implements Command {

	private Circle oldState;    
	private Circle newState;   
	private Circle tempState; 

	public UpdateCircleCmd(Circle oldState, Circle newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState = oldState.clone();
		
		oldState.getCenter().setX(newState.getCenter().getX());
		oldState.getCenter().setY(newState.getCenter().getY());
		oldState.getCenter().setColor(newState.getCenter().getColor());
		oldState.getCenter().setSelected(newState.getCenter().isSelected());

		oldState.setRadius(newState.getRadius());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());	
	    oldState.setSelected(newState.isSelected());
	    
	}

	@Override
	public void unexecute() {
		
		oldState.getCenter().setX(tempState.getCenter().getX());
        oldState.getCenter().setY(tempState.getCenter().getY());
        oldState.getCenter().setColor(tempState.getCenter().getColor());
        oldState.getCenter().setSelected(tempState.getCenter().isSelected());
		
		oldState.setSelected(tempState.isSelected());
	    oldState.setRadius(tempState.getRadius());
	    oldState.setColor(tempState.getColor());
	    oldState.setInnerColor(tempState.getInnerColor());
	}
	
	@Override
	public String toString() {
	    return "Updated: " + tempState.toString() + " -> " + newState.toString();
	}
}
