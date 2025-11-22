package MinnieMickey;

import static org.junit.Assert.*;
import org.junit.Test;

public class TwoDimRaggedArrayUtilityTestStudent {

    // Sample ragged array we will use in all tests
    // Row 0: 1  2  3
    // Row 1: 4  5
    // Row 2: 6  7  8  9
    private double[][] data = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
    };

    @Test
    public void testGetTotal() {
        // 1+2+3+4+5+6+7+8+9 = 45
        assertEquals(45.0, TwoDimRaggedArrayUtility.getTotal(data), 0.0001);
    }

    @Test
    public void testGetAverage() {
        // 9 numbers total, sum = 45, so average = 5
        assertEquals(5.0, TwoDimRaggedArrayUtility.getAverage(data), 0.0001);
    }

    @Test
    public void testGetRowTotal() {
        assertEquals(6.0, TwoDimRaggedArrayUtility.getRowTotal(data, 0), 0.0001);  // 1+2+3
        assertEquals(9.0, TwoDimRaggedArrayUtility.getRowTotal(data, 1), 0.0001);  // 4+5
        assertEquals(30.0, TwoDimRaggedArrayUtility.getRowTotal(data, 2), 0.0001); // 6+7+8+9
    }

    @Test
    public void testGetColumnTotal() {
        // Column 0: 1,4,6 = 11
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 0), 0.0001);
        // Column 1: 2,5,7 = 14
        assertEquals(14.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 1), 0.0001);
        // Column 2: 3,   ,8 = 11
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 2), 0.0001);
        // Column 3:     ,  ,9 = 9
        assertEquals(9.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 3), 0.0001);
    }

    @Test
    public void testRowHighLow() {
        // Row 0: {1,2,3}
        assertEquals(3.0, TwoDimRaggedArrayUtility.getHighestInRow(data, 0), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(data, 0));
        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInRow(data, 0), 0.0001);
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(data, 0));
    }

    @Test
    public void testColumnHighLow() {
        // Column 1 values: {2,5,7}
        assertEquals(7.0, TwoDimRaggedArrayUtility.getHighestInColumn(data, 1), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(data, 1));
        assertEquals(2.0, TwoDimRaggedArrayUtility.getLowestInColumn(data, 1), 0.0001);
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(data, 1));
    }

    @Test
    public void testArrayHighLow() {
        assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInArray(data), 0.0001);
        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInArray(data), 0.0001);
    }
}
