package MinnieMickey;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;

public class TwoDimRaggedArrayUtility {

    public static double[][] readFile(File file) throws FileNotFoundException {
        Scanner input = new Scanner(file);

        // We don't know how many rows there will be, so use ArrayList
        ArrayList<double[]> rows = new ArrayList<>();

        // Read file line by line
        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.length() == 0) continue;        // skip empty lines

            // Split the line by spaces 
            String[] parts = line.split(" ");
            double[] row = new double[parts.length];

            // Convert each piece to a double 
            for (int i = 0; i < parts.length; i++) {
                row[i] = Double.parseDouble(parts[i]);
            }

            // Add row 
            rows.add(row);
        }
        input.close();

        return rows.toArray(new double[rows.size()][]);
    }

    
    public static void writeToFile(double[][] data, File file) throws FileNotFoundException {
        PrintWriter out = new PrintWriter(file);

        // Loop through each row
        for (int r = 0; r < data.length; r++) {
            // Loop through each element in that row
            for (int c = 0; c < data[r].length; c++) {
                out.print(data[r][c]);
                // Add a space between numbers
                if (c < data[r].length - 1)
                    out.print(" ");
            }
  
            out.println();
        }
        out.close();
    }

    public static double getTotal(double[][] data) {
        double total = 0;
        // Go through each row and each column
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) { 
                total += data[r][c];
            }
        }
        return total;
    }

    public static double getAverage(double[][] data) {
        double total = getTotal(data);   // reuse getTotal
        int count = 0;

        // Count how many elements are in the ragged array
        for (int r = 0; r < data.length; r++)
            count += data[r].length;

        return total / count;
    }

    public static double getRowTotal(double[][] data, int row) {
        double total = 0;
        for (int c = 0; c < data[row].length; c++) {
            total += data[row][c];
        }
        return total;
    }

    public static double getColumnTotal(double[][] data, int column) {
        double total = 0;

        for (int r = 0; r < data.length; r++) {
            // Only add if this row has this column index
            if (column < data[r].length)
                total += data[r][column];
        }
        return total;
    }

    public static double getHighestInRow(double[][] data, int row) {
        double highest = data[row][0];   // start with first value

        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] > highest)
                highest = data[row][c];
        }
        return highest;
    }
   
    public static int getHighestInRowIndex(double[][] data, int row) {
        double highest = data[row][0];
        int index = 0;

        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] > highest) {
                highest = data[row][c];
                index = c;
            }
        }
        return index;
    }

    public static double getLowestInRow(double[][] data, int row) {
        double lowest = data[row][0];

        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < lowest)
                lowest = data[row][c];
        }
        return lowest;
    }

    public static int getLowestInRowIndex(double[][] data, int row) {
        double lowest = data[row][0];
        int index = 0;

        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < lowest) {
                lowest = data[row][c];
                index = c;
            }
        }
        return index;
    }

    public static double getHighestInColumn(double[][] data, int column) {
        double highest = -Double.MAX_VALUE;   // very small start value

        for (int r = 0; r < data.length; r++) {
            if (column < data[r].length && data[r][column] > highest)
                highest = data[r][column];
        }
        return highest;
    }

    public static int getHighestInColumnIndex(double[][] data, int column) {
        double highest = -Double.MAX_VALUE;
        int index = -1;

        for (int r = 0; r < data.length; r++) {
            if (column < data[r].length && data[r][column] > highest) {
                highest = data[r][column];
                index = r;
            }
        }
        return index;
    }

    public static double getLowestInColumn(double[][] data, int column) {
        double lowest = Double.MAX_VALUE;   // very large start value

        for (int r = 0; r < data.length; r++) {
            if (column < data[r].length && data[r][column] < lowest)
                lowest = data[r][column];
        }
        return lowest;
    }

    public static int getLowestInColumnIndex(double[][] data, int column) {
        double lowest = Double.MAX_VALUE;
        int index = -1;

        for (int r = 0; r < data.length; r++) {
            if (column < data[r].length && data[r][column] < lowest) {
                lowest = data[r][column];
                index = r;
            }
        }
        return index;
    }

    public static double getHighestInArray(double[][] data) {
        double highest = data[0][0];

        // Enhanced for-loops to go through every value
        for (double[] row : data)
            for (double v : row)
                if (v > highest)
                    highest = v;

        return highest;
    }
    public static double getLowestInArray(double[][] data) {
        double lowest = data[0][0];

        // Enhanced for-loops to go through every value
        for (double[] row : data)
            for (double v : row)
                if (v < lowest)
                    lowest = v;

        return lowest;
    }
}
