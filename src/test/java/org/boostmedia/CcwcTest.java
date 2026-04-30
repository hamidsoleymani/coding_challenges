package org.boostmedia;


import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CcwcTest {
    private final WcService wcService = new WcService();

    @Test
    void testWords() throws IOException {
        String input = "hello world";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        WcResult result = wcService.process(in);
        assertEquals(2, result.words());
    }

    @Test
    void testParseOptionAndFile() {
        CliParser parser = new CliParser();

        Command cmd = parser.parse(new String[]{"-l", "test.txt"});

        assertEquals(Option.LINES, cmd.option());
        assertEquals(Path.of("test.txt"), cmd.file());
        assertFalse(cmd.useStdin());
    }

    @Test
    void testCountBytes() throws IOException {
        WcService service = new WcService();

        var result = service.process(Path.of("test.txt"));

        assertEquals(342144, result.bytes());
    }

    @Test
    void testCountWords() throws IOException {
        WcService service = new WcService();

        var result = service.process(Path.of("test.txt"));

        assertEquals(58164, result.words());
    }

    @Test
    void testCountChars() throws IOException {
        WcService service = new WcService();

        var result = service.process(Path.of("test.txt"));

        assertEquals(342144, result.chars());
    }

    @Test
    void testParseDefault() {
        CliParser parser = new CliParser();

        Command cmd = parser.parse(new String[]{"test.txt"});

        assertEquals(Option.ALL, cmd.option());
        assertEquals(Path.of("test.txt"), cmd.file());
    }

    @Test
    void testParseStdin() {
        CliParser parser = new CliParser();

        Command cmd = parser.parse(new String[]{"-l"});

        assertEquals(Option.LINES, cmd.option());
        assertTrue(cmd.useStdin());
    }

    @Test
    void testNoArgs() {
        CliParser parser = new CliParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parse(new String[]{}));
    }

    @Test
    void testCountLines() throws IOException {
        WcService service = new WcService();

        var result = service.process(Path.of("test.txt"));

        assertEquals(7145, result.lines());
    }

    @Test
    void testFileNotFound() {
        WcService service = new WcService();
        assertThrows(IOException.class, () -> service.process(Path.of("fileNotExist.txt")));
    }

}