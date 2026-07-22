package FileWritingOperations;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class UsingFileOutputStream
{
    public static void main(String[] args) throws IOException {

        String location = "UsingFileOutputStream.txt";
        String contents = "Learning File Output stream operations";

        FileOutputStream fileOutputStream = new FileOutputStream(location);
        fileOutputStream.write(contents.getBytes());
        fileOutputStream.close();
    }
}


