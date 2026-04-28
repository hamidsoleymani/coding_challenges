package org.boostmedia;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.*;

public class ccwc {

    public static void main(String[] args) throws NoSuchFieldException, IOException {
        process(args);
    }

    public static String process(String[] args) throws NoSuchFieldException, IOException {
        if (args.length < 1) {
            throw new IllegalArgumentException("Please deliver a file name like  test.txt. E.g. ccwc -c test.txt or just ccwc test.txt");
        }
        String result = null;
        if (args.length == 2) {
            switch (args[0]) {
                case "-c": {
                    result = countByte(args[1]) + "";
                    println(result + "");
                    break;
                }
                case "-l":
                    result = countLine(args[1]) + "";
                    println(result + "");
                    break;
                case "-w":
                    result = countWords(args[1]) + "";
                    println(result + "");
                    break;
                case "-m":
                    result = countCharacters(args[1]) + "";
                    println(result + "");
                    break;
                default:
                    StringBuilder sb = new StringBuilder();
                    sb.append(countByte(args[0]));
                    sb.append("  ");
                    sb.append(countLine(args[0]));
                    sb.append("  ");
                    sb.append(countWords(args[0]));
                    result = sb.toString();
                    println(result);
            }

        } else {
            switch (args[0]) {
                case "-c": {
                    println(countByteFromIn(System.in) + "");
                    break;
                }
                case "-l":
                    result = countLineFromIn(System.in) + "";
                    println(result + "");
                    break;
            /*    case "-w":
                    result = countWords(args[1]) + "";
                    println(result + "");
                    break;
                case "-m":
                    result = countCharacters(args[1]) + "";
                    println(result + "");
                    break;

             */

            }
        }
        return result;
    }

    private static long countLineFromIn(InputStream in) throws IOException {
        long count = 0;
        int b;
        while ((b = in.read()) != -1) {
            if (b == '\n') count++;
        }
        return count;
    }

    private static long countByteFromIn(InputStream in) throws IOException {
        long count = 0;
        while (in.read() != -1) {
            count++;
        }
        return count;
    }


    private static Long countByte(String filename) throws NoSuchFieldException {
        Long size;
        try {
            size = Files.size(Path.of(filename));
        } catch (IOException e) {
            System.out.println(filename + " No such file or directory");
            throw new NoSuchFieldException(filename + " No such file or directory");
        }
        return size;
        //return Files.readAllBytes(Path.of(readFile(filename).toURI())).length;
    }

    private static Long countLine(String filename) throws IOException {
        Long lines;
        try (var linesStream = Files.lines(Path.of(filename))) {
            lines = linesStream.count();
        }
        return lines;
    }

    private static long countWords(String filename) throws IOException {
        try (var reader = Files.newBufferedReader(Path.of(filename))) {
            long count = 0;
            boolean inWord = false;
            int c;

            while ((c = reader.read()) != -1) {
                if (Character.isWhitespace(c)) {
                    inWord = false;
                } else {
                    if (!inWord) {
                        count++;
                        inWord = true;
                    }
                }
            }
            return count;
        }
    }

    private static long countCharacters(String filename) throws IOException {
        try (var reader = Files.newBufferedReader(Path.of(filename))) {
            long count = 0;
            int c;

            while ((c = reader.read()) != -1) {
                count++;
            }

            return count;
        }
    }

    private static void println(String value) {
        System.out.println(value);
    }

    private static void print(String value) {
        System.out.print(value);
    }

    private static URL readFile(String filename) {
        URL url = ccwc.class.getClassLoader().getResource(filename);
        return url;
    }

}
