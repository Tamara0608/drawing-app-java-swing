package command;

import Geometry.Rectangle;

public class UpdateRectangleCmd implements Command {

	private Rectangle oldState;
	private Rectangle newState;
	private Rectangle tempState=new Rectangle();

	public UpdateRectangleCmd(Rectangle oldState, Rectangle newState) {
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
	    return "OP:UPDATE" + 
	           " | TYPE:RECT" + 
	           " | ID:" + LogFmt.id(tempState) + 
	           " | OLD_DATA:" + LogFmt.data(tempState) + 
	           " | NEW_DATA:" + LogFmt.data(newState) + 
	           " | DRAW:" + LogFmt.draw(newState);
	}

}