package src;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class mapTest {

    private map calc;

    @Before
    public void setUp() {
        calc = new map();
    }

    @Test(expected = IllegalArgumentException.class)
    public void systolicTooLow() {
        calc.classify(60, 50);
    }

    @Test(expected = IllegalArgumentException.class)
    public void systolicTooHigh() {
        calc.classify(251, 100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void diastolicTooLow() {
        calc.classify(100, 30);
    }

    @Test(expected = IllegalArgumentException.class)
    public void diastolicTooHigh() {
        calc.classify(180, 151);
    }

    @Test(expected = IllegalArgumentException.class)
    public void systolicMustBeGreaterThanDiastolic() {
        calc.classify(100, 100);
    }

    @Test
    public void classifiesHighPressure() {
        assertEquals(BpCategory.HIGH, calc.classify(150, 95));
    }

    @Test
    public void classifiesLowPressure() {
        assertEquals(BpCategory.LOW, calc.classify(70, 40));
    }

    @Test
    public void classifiesAtRiskPressure() {
        assertEquals(BpCategory.AT_RISK, calc.classify(120, 75));
    }

    @Test
    public void classifiesNormalPressure() {
        assertEquals(BpCategory.NORMAL, calc.classify(110, 70));
    }

    @Test
    public void calculatesMeanArterialPressure() {
        assertEquals(93.3, calc.calculateMap(120, 80), 0.01);
    }
}
