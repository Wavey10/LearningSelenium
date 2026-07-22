package FileWritingOperations;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class UsingPath
{
    public static void main(String[] args) throws IOException {

        String location = "UsingPath.txt";
        String contents = "Learning Path";

        Path path = Paths.get(location);
        Files.write(path,contents.getBytes());

    }
}
