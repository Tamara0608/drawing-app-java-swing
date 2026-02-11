package strategy;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class DrawingBinarySaveStrategy implements SaveStrategy {

	@Override
	public void save(File file, Object data) throws Exception {

		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
			oos.writeObject(data);
		}
	}
}