package csvFiles;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CSVFileWriter {

    public static void main(String[] args) throws IOException {
        //TODO Auto-generated method stub

        String csvFileName = String.valueOf(new File("src/main/resources/example.csv"));

        FileWriter writer = new FileWriter(csvFileName);

        writer.append("Name, Age, Email \n"); //header
        writer.append("John, 30, john@gmail.com \n");
        writer.append("Smith, 20, smith@gmail.com \n");
        writer.append("Scott, 40, scoth@gmail.com \n");

        writer.close();

        System.out.println("CSV file created at:"+csvFileName);
    }
}
