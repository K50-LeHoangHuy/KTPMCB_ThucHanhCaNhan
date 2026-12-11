package edu.hcmue.edureg;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HocPhiTest {

    @Test
    void P1() {
        assertThrows(
            IllegalArgumentException.class,
            () -> HocPhi.tinhHocPhi(0, false, 'N')
        );
    }

    @Test
    void P2() {
        assertEquals(
            1500000.0,
            HocPhi.tinhHocPhi(3, false, 'N'),
            0.001
        );
    }

    @Test
    void P3() {
        assertEquals(
            1800000.0,
            HocPhi.tinhHocPhi(3, true, 'N'),
            0.001
        );
    }

    @Test
    void P4() {
        assertEquals(
            0.0,
            HocPhi.tinhHocPhi(3, false, 'A'),
            0.001
        );
    }

    @Test
    void P5() {
        assertEquals(
            750000.0,
            HocPhi.tinhHocPhi(3, false, 'B'),
            0.001
        );
    }
}