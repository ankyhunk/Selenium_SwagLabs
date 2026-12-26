package ankuragupta.swaglabs.data;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	public static List<String> getProducts() throws IOException {
		File file = new File(System.getProperty("user.dir")
				+ "/src/test/resources/PurchaseOrder.json");
		return new ObjectMapper().readValue(file, new TypeReference<List<String>>() {});
	}
}