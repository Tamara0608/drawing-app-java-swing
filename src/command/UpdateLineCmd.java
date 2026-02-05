package command;

import Geometry.Line;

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
		
		oldState.getStartPoint().setX(newState.getStartPoint().getX());
        oldState.getStartPoint().setY(newState.getStartPoint().getY());
        oldState.getStartPoint().setColor(newState.getStartPoint().getColor());
        
        oldState.getEndPoint().setX(newState.getEndPoint().getX());
        oldState.getEndPoint().setY(newState.getEndPoint().getY());
        oldState.getEndPoint().setColor(newState.getEndPoint().getColor());

        oldState.setColor(newState.getColor());
	}

	@Override
	public void unexecute() {
		
		oldState.getStartPoint().setX(tempState.getStartPoint().getX());
        oldState.getStartPoint().setY(tempState.getStartPoint().getY());
        oldState.getStartPoint().setColor(tempState.getStartPoint().getColor());
        
        oldState.getEndPoint().setX(tempState.getEndPoint().getX());
        oldState.getEndPoint().setY(tempState.getEndPoint().getY());
        oldState.getEndPoint().setColor(tempState.getEndPoint().getColor());

        oldState.setColor(tempState.getColor());
	}
	@Override
	public String toString() {
	    return "Updated Line: [" + tempState.toString() + "] to [" + newState.toString() + "]";
	}
}