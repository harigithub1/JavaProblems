package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._05_Medium_LC74_SearchA2DMatrix;

public class OlogmnO1_BinarySearch_OnAFlattened2DMatrix {
    public static boolean searchMatrix(int[][] matrix, int target) {
        int noOfRows = matrix.length;
        int noOfCols = matrix[0].length;
        int left = 0;
        int right = noOfRows * noOfCols - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            // Convert 1D index to 2D coordinates
            int row = mid / noOfCols;
            int col = mid % noOfCols;
            if (matrix[row][col] < target) {
                left = mid + 1;
            } else if (matrix[row][col] > target) {
                right = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };
        int target = 16;
        System.out.println("Target found: " + searchMatrix(matrix, target));
    }
}