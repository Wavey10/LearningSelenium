package FileWritingOperations;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterExample
{
    /*Why are we using buffered writer compared to file writer.
    File writer is operating on disk level, and it is affecting performance when doing large operations.
    Buffered writer improves performance.
     */

    public static void main(String[] args) throws IOException {

        String location="UsingBufferedWriter.txt";
        String contents="We are practicing Buffered Writer Example";

        FileWriter fileWriter1 = new FileWriter(location);

        BufferedWriter bufferedWriter = new BufferedWriter(fileWriter1);

        bufferedWriter.write(contents);
        bufferedWriter.close();
        fileWriter1.close();

    }
}
