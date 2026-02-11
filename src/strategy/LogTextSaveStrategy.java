package strategy;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class LogTextSaveStrategy implements SaveStrategy {

	@Override
	@SuppressWarnings("unchecked")
	public void save(File file, Object data) throws Exception {

		List<String> logLines = (List<String>) data;

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
			for (String line : logLines) {
				bw.write(line);
				bw.newLine();
			}
		}
	}
}