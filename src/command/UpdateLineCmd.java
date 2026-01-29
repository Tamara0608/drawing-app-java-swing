package command;

import Geometry.Line;
import Geometry.Point;

public class UpdateLineCmd implements Command {

	private Line oldState;    
	private Line newState;    
	private Line tempState = new Line(new Point(), new Point()); 

	public UpdateLineCmd(Line oldState, Line newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState.getStartPoint().setX(oldState.getStartPoint().getX());
		tempState.getStartPoint().setY(oldState.getStartPoint().getY());
		tempState.getEndPoint().setX(oldState.getEndPoint().getX());
		tempState.getEndPoint().setY(oldState.getEndPoint().getY());
		tempState.setColor(oldState.getColor());

	
		oldState.getStartPoint().setX(newState.getStartPoint().getX());
		oldState.getStartPoint().setY(newState.getStartPoint().getY());
		oldState.getEndPoint().setX(newState.getEndPoint().getX());
		oldState.getEndPoint().setY(newState.getEndPoint().getY());
		oldState.setColor(newState.getColor());
	}

	@Override
	public void unexecute() {
		
		oldState.getStartPoint().setX(tempState.getStartPoint().getX());
		oldState.getStartPoint().setY(tempState.getStartPoint().getY());
		oldState.getEndPoint().setX(tempState.getEndPoint().getX());
		oldState.getEndPoint().setY(tempState.getEndPoint().getY());
		oldState.setColor(tempState.getColor());
	}
}