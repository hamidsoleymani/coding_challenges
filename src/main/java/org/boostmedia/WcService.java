package org.boostmedia;

import java.io.IOException;
import java.io.InputStream;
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
}
