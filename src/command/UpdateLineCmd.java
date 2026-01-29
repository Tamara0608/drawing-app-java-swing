package command;

import Geometry.Line;
import Geometry.Point;

public class UpdateLineCmd implements Command {

	private Line oldState;    
	private Line newState;    
	private Line tempState;

	public UpdateLineCmd(Line oldState, Line newState) {
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		
		tempState = oldState.clone(); 

        oldState.setStartPoint(newState.getStartPoint().clone());
        oldState.setEndPoint(newState.getEndPoint().clone());
        oldState.setColor(newState.getColor());
	}

	@Override
	public void unexecute() {
		
		oldState.setStartPoint(tempState.getStartPoint().clone());
        oldState.setEndPoint(tempState.getEndPoint().clone());
        oldState.setColor(tempState.getColor());
	}
	@Override
	public String toString() {
	    return "Updated Line: [" + tempState.toString() + "] to [" + newState.toString() + "]";
	}
}