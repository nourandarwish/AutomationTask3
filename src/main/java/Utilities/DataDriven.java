package Utilities;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;

public class DataDriven {

    //Reads data once, reusable everywhere
    //DataDriven class → contains a jsonReader() method to read data from JSON file.

    private static JSONObject jsonObject;

    static {
        JSONParser parser = new JSONParser();
        try {
            jsonObject = (JSONObject) parser.parse(
                    new FileReader("src/test/resources/testData.json"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static JSONObject getTestData() {
        return jsonObject;
    }
}