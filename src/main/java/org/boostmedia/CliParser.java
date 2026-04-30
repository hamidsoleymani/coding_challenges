package org.boostmedia;

import java.nio.file.Path;

public class CliParser {

     Command parse(String[] args) {

        if (args.length == 0) {
            throw new IllegalArgumentException("Usage: ccwc [-c|-l|-w|-m] [file]");
        }

        // Case 1: only one argument
        if (args.length == 1) {
            String arg = args[0];

            if (arg.startsWith("-")) {
                // e.g. ccwc -l  (stdin)
                return new Command(
                        Option.from(arg),
                        null,
                        true
                );
            } else {
                // e.g. ccwc test.txt
                return new Command(
                        Option.ALL,
                        Path.of(arg),
                        false
                );
            }
        }

        // Case 2: two arguments
        if (args.length == 2) {
            String optionArg = args[0];
            String fileArg = args[1];

            return new Command(
                    Option.from(optionArg),
                    Path.of(fileArg),
                    false
            );
        }

        // Future: multiple files support
        throw new IllegalArgumentException("Too many arguments");
    }
}