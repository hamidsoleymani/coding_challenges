package org.boostmedia;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class WcService {

    WcResult process(Path path) throws IOException {
        try (InputStream in = Files.newInputStream(path)) {
            return process(in);
        }
    }

    WcResult process(InputStream in) throws IOException {
        long bytes = 0, lines = 0, words = 0, chars = 0;
        boolean inWord = false;
        int b;
        while ((b = in.read()) != -1) {
            bytes++;
            chars++;
            if (b == '\n') {
                lines++;
            }
            if (Character.isWhitespace(b)) {
                inWord = false;
            } else {
                if (!inWord) {
                    words++;
                    inWord = true;
                }
            }
        }
        return new WcResult(bytes, lines, words, chars);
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


    private static long countByte(String filename) throws NoSuchFieldException {
        long size;
        try {
            size = Files.size(Path.of(filename));
        } catch (IOException e) {
            System.out.println(filename + " No such file or directory");
            throw new NoSuchFieldException(filename + " No such file or directory");
        }
        return size;
        //return Files.readAllBytes(Path.of(readFile(filename).toURI())).length;
    }

    private static long countLine(String filename) throws IOException {
        long lines;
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


    private static URL readFile(String filename) {
        URL url = WcService.class.getClassLoader().getResource(filename);
        return url;
    }
}
