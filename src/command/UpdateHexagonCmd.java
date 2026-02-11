package command;

import Geometry.HexagonAdapter;

public class UpdateHexagonCmd implements Command {

	private HexagonAdapter oldState;
	private HexagonAdapter newState;
	private HexagonAdapter tempState = new HexagonAdapter();

	public UpdateHexagonCmd(HexagonAdapter oldState, HexagonAdapter newState) {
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
		return "OP:UPDATE" + " | TYPE:HEXAGON" + " | ID:" + LogFmt.id(tempState) + " | OLD_DATA:"
				+ LogFmt.data(tempState) + " | NEW_DATA:" + LogFmt.data(newState) + " | DRAW:" + LogFmt.draw(newState);
	}

}