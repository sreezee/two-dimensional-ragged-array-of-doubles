package MinnieMickey;

import static org.junit.Assert.*;
import org.junit.Test;

public class HolidayBonusTestStudent {

    private double[][] data = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
    };

    @Test
    public void testCalculateHolidayBonus() {
        // Expected bonuses:
        // Column 0: 1,4,6 → highest=6, lowest=1
        //     Row0: lowest = 1000
        //     Row1: other  = 2000
        //     Row2: highest= 5000
        //
        // Column 1: 2,5,7 → highest=7, lowest=2
        //     Row0: lowest = 1000
        //     Row1: other  = 2000
        //     Row2: highest= 5000
        //
        // Column 2: 3, -,8 → highest=8, lowest=3
        //     Row0: lowest = 1000
        //     Row2: highest= 5000
        //
        // Column 3: -, -,9 → highest=9, lowest=9
        //     Row2: highest=5000

        double[] bonus = HolidayBonus.calculateHolidayBonus(data);

        assertEquals(3000.0, bonus[0], 0.0001);   // 1000 + 1000 + 1000
        assertEquals(4000.0, bonus[1], 0.0001);   // 2000 + 2000
        assertEquals(20000.0, bonus[2], 0.0001);  // 5000+5000+5000+5000
    }

    @Test
    public void testCalculateTotalHolidayBonus() {
        double total = HolidayBonus.calculateTotalHolidayBonus(data);
        assertEquals(27000.0, total, 0.0001);
    }
}
