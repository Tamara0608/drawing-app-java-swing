package command;

import Geometry.HexagonAdapter;

public class UpdateHexagonCmd implements Command {

	private HexagonAdapter oldState;   
	private HexagonAdapter newState;   
	private HexagonAdapter tempState; 

	public UpdateHexagonCmd(HexagonAdapter oldState, HexagonAdapter newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState = (HexagonAdapter) oldState.clone();
		
		oldState.setX(newState.getX());
		oldState.setY(newState.getY());
		oldState.setRadius(newState.getRadius());
		oldState.setColor(newState.getColor());
		oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
	
		oldState.setX(tempState.getX());
		oldState.setY(tempState.getY());
		oldState.setRadius(tempState.getRadius());
		oldState.setColor(tempState.getColor());
		oldState.setInnerColor(tempState.getInnerColor());
	}
	
	@Override
	public String toString() {
		return "Updated: " + tempState.toString() + " -> " + newState.toString();
	}
}