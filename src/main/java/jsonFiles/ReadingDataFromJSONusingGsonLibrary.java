package jsonFiles;

import com.google.gson.Gson;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ReadingDataFromJSONusingGsonLibrary {

    public static void main(String[] args) throws FileNotFoundException {
        FileReader reader = new FileReader("src/main/resources/employee.json");

        Gson gson = new Gson();
        Person person = gson.fromJson(reader, Person.class);

        //access data
        System.out.println("First name:"+ person.getFirstName());
        System.out.println("Last name:"+ person.getLastName());

        for(Address address:person.getAddress()) {
            System.out.println("Street:"+address.getStreet());
            System.out.println("City:"+address.getCity());
            System.out.println("State:"+address.getState());
        }
    }
}
