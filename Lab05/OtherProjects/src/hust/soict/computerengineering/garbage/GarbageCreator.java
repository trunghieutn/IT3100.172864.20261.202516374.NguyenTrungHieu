package hust.soict.computerengineering.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class GarbageCreator {
    public static void main(String[] args) {
        String filename = "test.txt";

        try {
            byte[] inputBytes = Files.readAllBytes(Paths.get(filename));

            long startTime = System.currentTimeMillis();

            String outputString = "";

            for (byte b : inputBytes) {
                outputString += (char) b;
            }

            long endTime = System.currentTimeMillis();

            System.out.println("File size: " + inputBytes.length + " bytes");
            System.out.println("Processing time: "
                    + (endTime - startTime) + " ms");
            System.out.println("String length: " + outputString.length());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

