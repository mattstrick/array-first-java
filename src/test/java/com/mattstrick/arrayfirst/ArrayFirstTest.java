package com.mattstrick.arrayfirst;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ArrayFirstTest {

    @Test
    void returnsFirstElement() {
        var list = List.of("a", "b", "c", "d", "e", "f");
        assertEquals(Optional.of("a"), ArrayFirst.first(list));
    }

    @Test
    void returnsFirstN() {
        var list = List.of("a", "b", "c", "d", "e", "f");
        assertEquals(List.of("a", "b", "c"), ArrayFirst.first(list, 3));
    }

    @Test
    void returnsEmptyForEmptyList() {
        assertEquals(Optional.empty(), ArrayFirst.first(List.of()));
        assertTrue(ArrayFirst.first(List.<String>of(), 3).isEmpty());
    }
}
