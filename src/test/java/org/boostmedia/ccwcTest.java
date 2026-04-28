package org.boostmedia;


import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ccwcTest {


    @Test
    public void testOptionC() throws NoSuchFieldException, IOException {
        String[] parameters = {"-c", "test.txt"};
        String result = ccwc.process(parameters);
        assertEquals("342144", result);
    }

    @Test
    public void testOptionL() throws NoSuchFieldException, IOException {
        String[] parameters = {"-l", "./test.txt"};
        String result = ccwc.process(parameters);
        assertEquals("7145", result);
    }

    @Test
    public void testOptionW() throws NoSuchFieldException, IOException {
        String[] parameters = {"-w", "./test.txt"};
        String result = ccwc.process(parameters);
        assertEquals("58164", result);
    }

    @Test
    public void testOptionM() throws NoSuchFieldException, IOException {
        String[] parameters = {"-m", "./test.txt"};
        String result = ccwc.process(parameters);
        assertEquals("339248", result);
    }

    @Test
    public void testOptionDefault() throws NoSuchFieldException, IOException {
        String[] parameters = {"./test.txt"};
        String result = ccwc.process(parameters);
        assertEquals("342144  7145  58164", result);
    }

    @Test
    public void testOptionCIn() throws NoSuchFieldException, IOException {
      //  String[] parameters = {"-c"};
     //   String result = ccwc.process(parameters);
     //   assertEquals("342144", result);
    }

    @Test
    public void testOptionNoSufficientArgument() {
        String[] parameters = {};
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            ccwc.process(parameters);
        });
        assertEquals("Please deliver a file name like  test.txt. E.g. ccwc -c test.txt or just ccwc test.txt", ex.getMessage());

    }

    @Test
    public void testFileNotFileException() {
        assertThrows(NoSuchFieldException.class, () -> {
            String[] parameters = {"-c", "fileNotExist.txt"};
            ccwc.process(parameters);
        });
    }

}