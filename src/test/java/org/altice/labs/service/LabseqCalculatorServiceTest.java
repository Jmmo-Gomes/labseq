package org.altice.labs.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LabseqCalculatorServiceTest {

    private final LabseqCalculatorService service = new LabseqCalculatorService();

    @Test
    @DisplayName("Base cases are correct")
    void baseCases() {
        assertEquals("0", service.getLabSeq(0));
        assertEquals("1", service.getLabSeq(1));
        assertEquals("0", service.getLabSeq(2));
        assertEquals("1", service.getLabSeq(3));
    }

    @Test
    @DisplayName("Known values from the sequence")
    void knownValues() {
        assertEquals("2", service.getLabSeq(7));
        assertEquals("7", service.getLabSeq(14));
        assertEquals("15", service.getLabSeq(18));
        assertEquals("17", service.getLabSeq(19));
        assertEquals("634", service.getLabSeq(37));
        assertEquals("8505", service.getLabSeq(50));
    }

    @Test
    @DisplayName("Idempotent calls and cache reuse do not change results")
    void idempotentAndCacheReuse() {
        String v1 = service.getLabSeq(37);
        String v2 = service.getLabSeq(12);
        String v3 = service.getLabSeq(40);
        String v1again = service.getLabSeq(37);
        String v3again = service.getLabSeq(40);

        assertEquals("634", v1);
        assertEquals("4", v2);
        assertEquals("1155", v3);
        assertEquals(v1, v1again);
        assertEquals(v3, v3again);
    }
}
