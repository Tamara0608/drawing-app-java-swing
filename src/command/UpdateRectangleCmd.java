package command;

import Geometry.Rectangle;

public class UpdateRectangleCmd implements Command {

	private Rectangle oldState;    
	private Rectangle newState;    
	private Rectangle tempState;

	public UpdateRectangleCmd(Rectangle oldState, Rectangle newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState = oldState.clone();

		oldState.setPoint(newState.getPoint().clone());
		oldState.setHeight(newState.getHeight());
		oldState.setWidth(newState.getWidth());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
		
		oldState.setPoint(tempState.getPoint().clone());
		oldState.setHeight(tempState.getHeight());
		oldState.setWidth(tempState.getWidth());
		oldState.setColor(tempState.getColor());
		oldState.setInnerColor(tempState.getInnerColor());
	}
	
	@Override
	public String toString() {
	    return "Updated Rectangle: [" + tempState.toString() + "] to [" + newState.toString() + "]";
	}
}