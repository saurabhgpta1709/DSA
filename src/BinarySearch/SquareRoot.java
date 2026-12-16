package BinarySearch;
/*********************ProblemStatement****************************
Find integer square root.
Example
x = 25
Output = 5
x = 20
Output = 4
 ******************************************************************/

/*************************Logic************************************
 Answer lies between:
 1 and x
 ******************************************************************/
public class SquareRoot {
    public static void main(String[] args) {
        System.out.println(mySqrt(25));
    }
    public static int mySqrt(int x) {

        int left = 1;
        int right = x;
        int ans = 0;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            long square = (long) mid * mid;

            if (square == x)
                return mid;

            if (square < x) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }
}
