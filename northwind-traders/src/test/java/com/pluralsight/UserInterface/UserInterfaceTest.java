package com.pluralsight.UserInterface;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserInterfaceTest {
    @Test
    void TestValidChoice() {
        UserInterface ui = new UserInterface();
        assertTrue(ui.isValidChoice(1));
        assertTrue(ui.isValidChoice(2));
        assertTrue(ui.isValidChoice(0));

    }
    @Test
    void testInvalidChoice() {
        UserInterface ui = new UserInterface();

        assertFalse(ui.isValidChoice(3));
        assertFalse(ui.isValidChoice(-1));
    }

}