package jsonFiles;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;

public class ReadingJSONFileUsingjsonsimpleLibrary {

    public static void main(String[] args) throws IOException, ParseException {
        //TODO Auto-generated method stub

        JSONParser jsonParser = new JSONParser();

        FileReader reader = new FileReader("src/main/resources/employee.json");

//        Object obj = jsonParser.parse(reader);

        JSONObject empjsonobj = (JSONObject) jsonParser.parse(reader);

        String fname = (String) empjsonobj.get("firstName");
        String lname = (String) empjsonobj.get("lastName");
        System.out.println("First name:" +fname);
        System.out.println("Last name:"+lname);

        JSONArray addressArray = (JSONArray) empjsonobj.get("address");

        for(int i = 0; i < addressArray.size(); i++) {
            JSONObject address = (JSONObject) addressArray.get(i);
            String street = (String) address.get("street");
            String city = (String) address.get("city");
            String state = (String) address.get("state");

            System.out.println(street+"\t"+city+"\t"+state);
        }
    }
}
