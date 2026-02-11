package strategy;

import java.io.File;

public interface SaveStrategy {

	void save(File file, Object data) throws Exception;
}