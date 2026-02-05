package command;

import Geometry.Donut;

public class UpdateDonutCmd implements Command {

	private Donut oldState;
	private Donut newState;
	private Donut tempState;

	public UpdateDonutCmd(Donut oldState, Donut newState) {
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
		oldState.setInnerRadius(newState.getInnerRadius());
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

        oldState.setRadius(tempState.getRadius());
        oldState.setInnerRadius(tempState.getInnerRadius());
        oldState.setColor(tempState.getColor());
        oldState.setInnerColor(tempState.getInnerColor());
        oldState.setSelected(tempState.isSelected());

	}

	@Override
	public String toString() {
		return "Updated Donut: [" + tempState.toString() + "] to [" + newState.toString() + "]";
	}
}