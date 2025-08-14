package propertyFiles;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WritePropertiesFile {

    public static void main(String[] args) throws IOException {
        //TODO Auto-generated method sub

        Properties properties = new Properties();

        properties.setProperty("name", "Pavan");
        properties.setProperty("email", "abc@gmail.com");
        properties.setProperty("age", "35");

        String filePath = String.valueOf(new File("src/main/resources/example.properties"));

        FileOutputStream file = new FileOutputStream(filePath);

        properties.store(file, "Sample data in properties file..");

        file.close();

        System.out.println("Properties have been written into " + filePath);
    }
}
