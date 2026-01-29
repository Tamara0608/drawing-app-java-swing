package command;

import Geometry.Donut;
import Geometry.Point;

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
		
        oldState.setCenter(newState.getCenter().clone());
        oldState.setRadius(newState.getRadius());
        oldState.setInnerRadius(newState.getInnerRadius());
        oldState.setColor(newState.getColor());
        oldState.setInnerColor(newState.getInnerColor());
	}

	@Override
	public void unexecute() {
		
		oldState.setCenter(tempState.getCenter().clone());
        oldState.setRadius(tempState.getRadius());
        oldState.setInnerRadius(tempState.getInnerRadius());
        oldState.setColor(tempState.getColor());
        oldState.setInnerColor(tempState.getInnerColor());
	}
	
	@Override
	public String toString() {
	    return "Updated Donut: [" + tempState.toString() + "] to [" + newState.toString() + "]";
	}
}