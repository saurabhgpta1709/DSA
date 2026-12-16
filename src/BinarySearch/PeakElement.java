package BinarySearch;

/***************ProblemStatement***********************
 * Return index of a peak element.
 * A peak element is greater than its neighbors.
 * Example
 * nums = [1,2,3,1]
 * Output = 2
 ******************************************************/

/*******************Logic*******************
 nums[mid] < nums[mid+1]
 Peak lies on right.
 Else peak lies on left.

 O(log n)
 *******************************************/
public class PeakElement {
    public static void main(String[] args) {
        int [] arr = {4,5,6,7,0,1,2};
        int peakNum = findPeakElement(arr);
        System.out.println(peakNum);
    }

    public static int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
