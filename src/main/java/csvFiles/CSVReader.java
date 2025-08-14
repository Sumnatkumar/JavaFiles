package csvFiles;

import java.io.*;
import java.util.Scanner;

public class CSVReader {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub

        File file = new File(String.valueOf(new File("src/main/resources/example.csv")));

        Scanner sc = new Scanner(file);

        sc.useDelimiter(",");

        while (sc.hasNext())
        {
            System.out.print(sc.next()+"\t");
        }

        sc.close();

        /*String csvFileName = String.valueOf(new File("src/main/resources/example.csv"));
        FileReader reader = new FileReader(csvFileName);

        BufferedReader bfrreader = new BufferedReader(reader);

        String line;

        while ((line=bfrreader.readLine()) != null)
        {
            String[] data = line.split(",");
            for(String value:data)
            {
                System.out.print(value+"\t");
            }
            System.out.println();
        }*/
    }
}
