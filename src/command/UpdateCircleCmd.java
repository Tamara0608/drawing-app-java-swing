package command;

import Geometry.Circle;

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

		tempState.clone(oldState);
		oldState.clone(newState);

	}

	@Override
	public void unexecute() {

		oldState.clone(tempState);

	}

	@Override
	public String toString() {
		return "OP:UPDATE" + " | TYPE:CIRCLE" + " | ID:" + LogFmt.id(tempState) + " | OLD_DATA:"
				+ LogFmt.data(tempState) + " | NEW_DATA:" + LogFmt.data(newState) + " | DRAW:" + LogFmt.draw(newState);
	}

}
