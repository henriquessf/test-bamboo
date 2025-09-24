package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {



    @Test
    void greet_withName() {
        App app = new App();
        assertEquals("Hello, Pablo!", app.greet("Pablo"));
    }
    @Test
    void greet_default() {
        App app = new App();
        assertEquals("Hello, World!", app.greet(""));
    }
}
