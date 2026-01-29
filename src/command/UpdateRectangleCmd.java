package command;

import Geometry.Point;
import Geometry.Rectangle;

public class UpdateRectangleCmd implements Command {

	private Rectangle oldState;    
	private Rectangle newState;    
	private Rectangle tempState = new Rectangle(new Point(), 0, 0);

	public UpdateRectangleCmd(Rectangle oldState, Rectangle newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState.getPoint().setX(oldState.getPoint().getX());
		tempState.getPoint().setY(oldState.getPoint().getY());
		tempState.setHeight(oldState.getHeight());
		tempState.setWidth(oldState.getWidth());
		tempState.setColor(oldState.getColor());
		tempState.setInnerColor(oldState.getInnerColor());

	
		oldState.getPoint().setX(newState.getPoint().getX());
		oldState.getPoint().setY(newState.getPoint().getY());
		oldState.setHeight(newState.getHeight());
		oldState.setWidth(newState.getWidth());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
		
		oldState.getPoint().setX(tempState.getPoint().getX());
		oldState.getPoint().setY(tempState.getPoint().getY());
		oldState.setHeight(tempState.getHeight());
		oldState.setWidth(tempState.getWidth());
		oldState.setColor(tempState.getColor());
		oldState.setInnerColor(tempState.getInnerColor());
	}
}