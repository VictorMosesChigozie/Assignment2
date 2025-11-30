package java_assignment2;

public class Main {

    public static double[][] idw(double[][] data) {
        int rows = data.length;
        int cols = data[0].length;
        double[][] output = new double[rows][cols];
        
        // Go through each cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                
                // If it's a real number, just copy it
                if (!Double.isNaN(data[i][j])) {
                    output[i][j] = data[i][j];
                } else {
                    // Need to calculate this missing value
                    double totalWeight = 0;
                    double totalValue = 0;
                    boolean foundExact = false;
                    
                    // Check all other cells
                    for (int otherI = 0; otherI < rows; otherI++) {
                        for (int otherJ = 0; otherJ < cols; otherJ++) {
                            
                            // Only use cells that have actual numbers
                            if (!Double.isNaN(data[otherI][otherJ])) {
                                int dx = otherI - i;
                                int dy = otherJ - j;
                                double dist = Math.sqrt(dx * dx + dy * dy);
                                
                                // If we found the exact spot, use that value
                                if (dist == 0) {
                                    output[i][j] = data[otherI][otherJ];
                                    foundExact = true;
                                    break;
                                }
                                
                                // Weight is 1 divided by distance squared
                                double w = 1.0 / (dist * dist);
                                totalValue += w * data[otherI][otherJ];
                                totalWeight += w;
                            }
                        }
                        if (foundExact) break;
                    }
                    
                    // Calculate the final value if we didn't find exact match
                    if (!foundExact && totalWeight > 0) {
                        output[i][j] = totalValue / totalWeight;
                    }
                }
            }
        }
        
        return output;
    }
    public static void main(String[] args) {
        // Test the example from assignment
        double[][] test1 = {
            {1.0, Double.NaN, 3.0},
            {Double.NaN, Double.NaN, 2.0},
            {4.0, 5.0, Double.NaN}
        };
        
        System.out.println("Before:");
        showGrid(test1);
        
        double[][] result = idw(test1);
        
        System.out.println("After:");
        showGrid(result);
        
        // Quick second test
        System.out.println("Test 2:");
        double[][] test2 = {{10, Double.NaN}, {Double.NaN, 20}};
        showGrid(idw(test2));
    }
    
    // Just to see what's happening
    static void showGrid(double[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (Double.isNaN(grid[i][j])) {
                    System.out.print("NaN ");
                } else {
                    System.out.print(String.format("%.2f ", grid[i][j]));
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}

