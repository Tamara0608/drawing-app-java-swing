package command;

import Geometry.Line;

public class UpdateLineCmd implements Command {

	private Line oldState;
	private Line newState;
	private Line tempState = new Line();

	public UpdateLineCmd(Line oldState, Line newState) {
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
		return "OP:UPDATE" + " | TYPE:LINE" + " | ID:" + LogFmt.id(tempState) + " | OLD_DATA:" + LogFmt.data(tempState)
				+ " | NEW_DATA:" + LogFmt.data(newState) + " | DRAW:" + LogFmt.draw(newState);
	}

}