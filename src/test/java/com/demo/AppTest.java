package com.demo;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    void addtest(){
        assertEquals(5,App.add(2, 3));
    }
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
}
