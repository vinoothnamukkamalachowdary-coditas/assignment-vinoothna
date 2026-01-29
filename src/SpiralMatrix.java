class SpiralMatrix {
    public static void main(String[] args) {

        // Matrix input
        int[][] matrix = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12},
                {13,14, 15,16}
        };

        // Boundary variables
        int top = 0;                    // first row
        int bottom = matrix.length - 1; // last row
        int left = 0;                   // first column
        int right = matrix[0].length - 1; // last column

        // Loop until all elements are printed
        while (top <= bottom && left <= right) {

            // Print top row (left → right)
            for (int col = left; col <= right; col++) {
                System.out.print(matrix[top][col] + " ");
            }
            top++; // move top boundary down

            // Print right column (top → bottom)
            for (int row = top; row <= bottom; row++) {
                System.out.print(matrix[row][right] + " ");
            }
            right--; // move right boundary left

            // Print bottom row (right → left)
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    System.out.print(matrix[bottom][col] + " ");
                }
                bottom--; // move bottom boundary up
            }

            // Print left column (bottom → top)
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    System.out.print(matrix[row][left] + " ");
                }
                left++; // move left boundary right
            }
        }
    }
}