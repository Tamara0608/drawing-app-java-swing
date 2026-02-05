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

		oldState.getPoint().setX(newState.getPoint().getX());
		oldState.getPoint().setY(newState.getPoint().getY());
		oldState.getPoint().setColor(newState.getPoint().getColor());
		oldState.getPoint().setSelected(newState.getPoint().isSelected());

		oldState.setHeight(newState.getHeight());
		oldState.setWidth(newState.getWidth());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
		oldState.setSelected(newState.isSelected());
	}

	@Override
	public void unexecute() {

		oldState.getPoint().setX(tempState.getPoint().getX());
		oldState.getPoint().setY(tempState.getPoint().getY());
		oldState.getPoint().setColor(tempState.getPoint().getColor());
		oldState.getPoint().setSelected(tempState.getPoint().isSelected());

		oldState.setHeight(tempState.getHeight());
		oldState.setWidth(tempState.getWidth());
		oldState.setColor(tempState.getColor());
		oldState.setInnerColor(tempState.getInnerColor());
		oldState.setSelected(tempState.isSelected());
	}

	@Override
	public String toString() {
		return "Updated Rectangle: [" + tempState.toString() + "] to [" + newState.toString() + "]";
	}
}