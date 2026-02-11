package command;

import Geometry.Point;

public class UpdatePointCmd implements Command {
	private Point oldState;
	private Point newState;
	private Point tempState = new Point();

	public UpdatePointCmd(Point oldState, Point newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {

		tempState.clone(oldState);
		oldState.clone(newState);

	}

	@Override
	public void unexecute() {

		oldState.clone(tempState);
	}

	@Override
	public String toString() {
		return "OP:UPDATE" + " | TYPE:POINT" + " | ID:" + LogFmt.id(tempState) + " | OLD_DATA:" + LogFmt.data(tempState)
				+ " | NEW_DATA:" + LogFmt.data(newState) + " | DRAW:" + LogFmt.draw(newState);
	}
}