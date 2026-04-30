package org.boostmedia;

enum Option {
    BYTES, LINES, WORDS, CHARS, ALL;

    static Option from(String arg) {
        return switch (arg) {
            case "-c" -> BYTES;
            case "-l" -> LINES;
            case "-w" -> WORDS;
            case "-m" -> CHARS;
            default -> ALL;
        };
    }
}
