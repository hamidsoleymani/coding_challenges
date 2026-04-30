package org.boostmedia;


public class Ccwc {

    public static void main(String[] args) throws Exception {
        CliParser parser = new CliParser();
        WcService service = new WcService();

        Command command = parser.parse(args);

        WcResult result;

        if (command.useStdin()) {
            result = service.process(System.in);
        } else {
            result = service.process(command.file());
        }

       System.out.print(format(result, command.option()));
    }

    private static String format(WcResult r, Option option) {
        return switch (option) {
            case BYTES -> String.valueOf(r.bytes());
            case LINES -> String.valueOf(r.lines());
            case WORDS -> String.valueOf(r.words());
            case CHARS -> String.valueOf(r.chars());
            case ALL -> r.bytes() + " " + r.lines() + " " + r.words();
        };
    }
}
