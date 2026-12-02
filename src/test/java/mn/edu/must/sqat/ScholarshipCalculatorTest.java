package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    private ScholarshipCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new ScholarshipCalculator();
    }

    // letterGrade: яг зөв үнэлгээг шалгах

    @Test
    void letterGrade_returnsCorrectGrades() {
        assertEquals("A", calc.letterGrade(90));
        assertEquals("A", calc.letterGrade(100));
        assertEquals("B", calc.letterGrade(80));
        assertEquals("B", calc.letterGrade(89.99));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("C", calc.letterGrade(79.99));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("D", calc.letterGrade(69.99));
        assertEquals("F", calc.letterGrade(0));
        assertEquals("F", calc.letterGrade(59.99));
    }

    @Test
    void letterGrade_checksBoundaryValues() {
        assertEquals("F", calc.letterGrade(59.999));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("D", calc.letterGrade(69.999));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("C", calc.letterGrade(79.999));
        assertEquals("B", calc.letterGrade(80));
        assertEquals("B", calc.letterGrade(89.999));
        assertEquals("A", calc.letterGrade(90));
    }

    @Test
    void letterGrade_invalidInputs_throwException() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(101));
    }

    // gpa: тооцооллын яг зөв үр дүнг шалгах

    @Test
    void gpa_calculatesCorrectAverage() {
        assertEquals(4.0, calc.gpa(new double[]{95}));
        assertEquals(3.0, calc.gpa(new double[]{85}));
        assertEquals(2.0, calc.gpa(new double[]{75}));
        assertEquals(1.0, calc.gpa(new double[]{65}));
        assertEquals(0.0, calc.gpa(new double[]{40}));
    }

    @Test
    void gpa_calculatesMixedGradesCorrectly() {
        assertEquals(2.0,
                calc.gpa(new double[]{95, 85, 75, 65, 40}));

        assertEquals(3.5,
                calc.gpa(new double[]{95, 85}));

        assertEquals(0.5,
                calc.gpa(new double[]{65, 40}));
    }

    @Test
    void gpa_invalidInputs_throwException() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{}));
    }

    // scholarship: тэтгэлгийн хувь болон нөхцөлийн заагийг шалгах

    @Test
    void scholarship_returnsCorrectAmounts() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
    }

    @Test
    void scholarship_checksExactThresholds() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.79, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));

        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.39, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));

        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(2.99, 15, false));
    }

    @Test
    void scholarship_violationAlwaysGivesZero() {
        assertEquals(0, calc.scholarship(4.0, 20, true));
        assertEquals(0, calc.scholarship(3.8, 15, true));
        assertEquals(0, calc.scholarship(3.0, 12, true));
    }

    @Test
    void scholarship_invalidInputs_throwException() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(-0.1, 10, false));
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.0, -1, false));
    }

    @Test
    void scholarship_validGpaAndCreditBoundaries() {
        assertEquals(0, calc.scholarship(0, 0, false));
        assertEquals(100, calc.scholarship(4, 15, false));
    }
}
