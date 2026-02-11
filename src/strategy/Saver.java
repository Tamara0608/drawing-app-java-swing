package strategy;

import java.io.File;

public class Saver {
	private SaveStrategy strategy;

	public Saver(SaveStrategy strategy) {
		this.strategy = strategy;
	}

	public void setStrategy(SaveStrategy strategy) {
		this.strategy = strategy;
	}

	public void save(File file, Object data) throws Exception {
		strategy.save(file, data);
	}
}