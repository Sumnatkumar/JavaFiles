package jsonFiles;



import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class ReadingDataFromJSONUsingJacksonLibrary {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub

        ObjectMapper objectMapper = new ObjectMapper();

        File file = new File("src/main/resources/employee.json");

        //Read JSON data from the file and map to Person class
        Person person = objectMapper.readValue(file,Person.class);

        System.out.println("Firstname:"+person.getFirstName());
        System.out.println("lastname:"+person.getLastName());

        System.out.println("Address....");
        for(Address address:person.getAddress())
        {
            System.out.println("Street:" +address.getStreet());
            System.out.println("city:"+address.getCity());
            System.out.println("state:"+address.getState());
        }
    }
}
