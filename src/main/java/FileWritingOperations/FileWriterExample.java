package FileWritingOperations;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExample {

    public static void main(String[] args) throws IOException {
        String location = "UsingFileWriter.txt";
        String contents = "Learning File related operations";

        FileWriter fileWriter = new FileWriter(location);
        fileWriter.write(contents);

        fileWriter.close();

    }

}
