package BinarySearch;
/*
Each row is sorted and the first element of every row is greater than the last element of the previous row.
Example
[
 [1,3,5],
 [7,9,11],
 [13,15,17]
]
target = 9
Output = true
 */

/*************Logic**************
 Treat matrix as a sorted 1D array.
 1 3 5 7 9 11 13 15 17
 row = mid / cols
 col = mid % cols
 ********************************/

public class SearchIn2DMatrix {
    public static void main(String[] args) {
        int[][] matrix = {
                {1,3,5},
                {7,9,11},
                {13,15,17}
        };

        int target = 9;
        System.out.println(searchMatrix(matrix, target)); // true
    }
    public static boolean searchMatrix(
            int[][] matrix,
            int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int left = 0;
        int right = rows * cols - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int value =
                    matrix[mid / cols][mid % cols];

            if (value == target)
                return true;

            if (value < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return false;
    }
}
