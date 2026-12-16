package ArrayProblems;

public class ProductOfArrayExceptSelf {


    public static void main(String[] args) {
        int [] arr = {1,2,3,4};
        int [] result = productExceptSelf(arr);
        for (int i : result) {
            System.out.print(i+" ");
        }
    }

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] output = new int[n];

        // Calculate the prefix products
        output[0] = 1;
        for (int i = 1; i < n; i++) {
            output[i] = output[i - 1] * nums[i - 1];
        }

        // Calculate the suffix products and multiply with the prefix products
        int suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            output[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }

        return output;
    }
}
