package MinnieMickey;

public class HolidayBonus {

    // ---- CONSTANT BONUS AMOUNTS (change numbers if your professor says so) ----
    public static final double HIGHEST_BONUS = 5000.0;
    public static final double LOWEST_BONUS  = 1000.0;
    public static final double OTHER_BONUS   = 2000.0;

    /**
     * 1. calculateHolidayBonus
     * Returns an array where each element is the total holiday bonus
     * for one store (one row in the sales array).
     */
    public static double[] calculateHolidayBonus(double[][] data) {

        // One bonus total for each store (row)
        double[] bonuses = new double[data.length];

        // Find max number of columns (ragged array!)
        int maxCols = 0;
        for (int r = 0; r < data.length; r++) {
            if (data[r].length > maxCols) {
                maxCols = data[r].length;
            }
        }

        // Go through each column (category)
        for (int column = 0; column < maxCols; column++) {

            // Use utility methods to find highest & lowest in this column
            double highest = TwoDimRaggedArrayUtility.getHighestInColumn(data, column);
            double lowest  = TwoDimRaggedArrayUtility.getLowestInColumn(data, column);

            // If nobody has positive sales in this column, skip it
            if (highest <= 0) {
                continue;
            }

            // For each store (row), decide which bonus they get in this column
            for (int row = 0; row < data.length; row++) {

                // Skip rows that don't have this column
                if (column >= data[row].length) {
                    continue;
                }

                double sales = data[row][column];

                // Only positive sales get a bonus
                if (sales > 0) {
                    if (sales == highest) {
                        bonuses[row] += HIGHEST_BONUS;
                    } else if (sales == lowest && lowest > 0) {
                        bonuses[row] += LOWEST_BONUS;
                    } else {
                        bonuses[row] += OTHER_BONUS;
                    }
                }
            }
        }

        return bonuses;
    }

    /**
     * 2. calculateTotalHolidayBonus
     * Returns the sum of all store bonuses in the district.
     */
    public static double calculateTotalHolidayBonus(double[][] data) {
        double[] bonuses = calculateHolidayBonus(data); // reuse method 1
        double total = 0;

        for (double b : bonuses) {
            total += b;
        }

        return total;
    }
}

