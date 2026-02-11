package command;

import Geometry.Donut;

public class UpdateDonutCmd implements Command {

	private Donut oldState;
	private Donut newState;
	private Donut tempState = new Donut();

	public UpdateDonutCmd(Donut oldState, Donut newState) {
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
		return "OP:UPDATE" + " | TYPE:DONUT" + " | ID:" + LogFmt.id(tempState) + " | OLD_DATA:" + LogFmt.data(tempState)
				+ " | NEW_DATA:" + LogFmt.data(newState) + " | DRAW:" + LogFmt.draw(newState);
	}

}
