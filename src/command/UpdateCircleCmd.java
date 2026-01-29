package command;

import Geometry.Circle;
import Geometry.Point;

public class UpdateCircleCmd implements Command {

	private Circle oldState;    
	private Circle newState;   
	private Circle tempState = new Circle(); 

	public UpdateCircleCmd(Circle oldState, Circle newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState.setCenter(new Point(oldState.getCenter().getX(), oldState.getCenter().getY()));
		tempState.setRadius(oldState.getRadius());
		tempState.setColor(oldState.getColor());
		tempState.setInnerColor(oldState.getInnerColor());

		oldState.getCenter().setX(newState.getCenter().getX());
		oldState.getCenter().setY(newState.getCenter().getY());
		oldState.setRadius(newState.getRadius());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
		
		oldState.getCenter().setX(tempState.getCenter().getX());
		oldState.getCenter().setY(tempState.getCenter().getY());
		oldState.setRadius(tempState.getRadius());
		oldState.setColor(tempState.getColor());
		oldState.setInnerColor(tempState.getInnerColor());
	}
}
