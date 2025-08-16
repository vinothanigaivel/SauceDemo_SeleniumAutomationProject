package utilities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;

public class TestDataUtil {
	/**
	 * Reads data from a CSV file and returns it as a 2D Object array. The first
	 * line of the CSV file is skipped, assuming it contains headers.
	 *
	 * @return 2D Object array containing the data from the CSV file
	 * @throws IOException if there is an error reading the file
	 */

	@DataProvider(name = "loginData")
	public Object[][] readData() throws IOException {
	    List<Object[]> data = new ArrayList<>();
		String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\csvData.csv";

	    BufferedReader reader = new BufferedReader(new FileReader(filePath));
	    String line;
	    reader.readLine(); // skip header
	    while ((line = reader.readLine()) != null) {
	        String[] parts = line.split(",");
	        data.add(new Object[]{parts[0], parts[1]});
	    }
	    reader.close();
	    return data.toArray(new Object[0][]);
	}
	


}
