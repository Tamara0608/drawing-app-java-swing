package command;

import Geometry.Circle;
import Geometry.Point;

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
		oldState.setRadius(newState.getRadius());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
		
		oldState.setCenter(tempState.getCenter().clone()); 
	    oldState.setRadius(tempState.getRadius());
	    oldState.setColor(tempState.getColor());
	    oldState.setInnerColor(tempState.getInnerColor());
	}
	
	@Override
	public String toString() {
	    return "Updated: " + tempState.toString() + " -> " + newState.toString();
	}
}
