package command;

import Geometry.Donut;
import Geometry.Point;

public class UpdateDonutCmd implements Command {

	private Donut oldState;    
	private Donut newState;    
	private Donut tempState = new Donut(new Point(), 0, 0); 

	public UpdateDonutCmd(Donut oldState, Donut newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState.getCenter().setX(oldState.getCenter().getX());
		tempState.getCenter().setY(oldState.getCenter().getY());
		tempState.setRadius(oldState.getRadius());
		tempState.setInnerRadius(oldState.getInnerRadius());
		tempState.setColor(oldState.getColor());
		tempState.setInnerColor(oldState.getInnerColor());

		oldState.getCenter().setX(newState.getCenter().getX());
		oldState.getCenter().setY(newState.getCenter().getY());
		oldState.setRadius(newState.getRadius());
		oldState.setInnerRadius(newState.getInnerRadius());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
		
		oldState.getCenter().setX(tempState.getCenter().getX());
		oldState.getCenter().setY(tempState.getCenter().getY());
		oldState.setRadius(tempState.getRadius());
		oldState.setInnerRadius(tempState.getInnerRadius());
		oldState.setColor(tempState.getColor());
		oldState.setInnerColor(tempState.getInnerColor());
	}
}