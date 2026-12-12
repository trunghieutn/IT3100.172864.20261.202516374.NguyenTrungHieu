package hust.soict.computerengineering.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class NoGarbage {
    public static void main(String[] args) {
        String filename = "test.txt";

        try {
            byte[] inputBytes = Files.readAllBytes(Paths.get(filename));

            long startTime = System.currentTimeMillis();

            StringBuffer output = new StringBuffer();

            for (byte b : inputBytes) {
                output.append((char) b);
            }

            long endTime = System.currentTimeMillis();

            System.out.println("File size: " + inputBytes.length + " bytes");
            System.out.println("Processing time: "
                    + (endTime - startTime) + " ms");
            System.out.println("String length: " + output.length());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
