package edu.frederick;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArcTest {
    @Test
    void testArcConstructorAndGetters() {
        Arc arc = new Arc(1, 2, 3.5);

        assertEquals(1, arc.getNodeId1());
        assertEquals(2, arc.getNodeId2());
        assertEquals(3.5, arc.getLength(), 0.0001);
    }

    @Test
    void testArcSetters() {
        Arc arc = new Arc(1, 2, 3.5);
        
        arc.setNodeId1(10);
        arc.setNodeId2(20);
        arc.setLength(5.0);

        assertEquals(10, arc.getNodeId1());
        assertEquals(20, arc.getNodeId2());
        assertEquals(5.0, arc.getLength(), 0.0001);
    }
}
