package Stack;

import java.util.Stack;

/*
Find number of days until warmer temperature.
Example

Input:
[73,74,75,71,69,72,76,73]
Output:
[1,1,4,2,1,1,0,0]
 */
public class DailyTemperature {
    public static void main(String[] args) {
        int [] arr = {1,6,4,10,2,5};
        int [] result  = dailyTemperatures(arr);
        for (int i: result){
            System.out.print(i+",");
        }
    }

    public static int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i = n - 1; i >= 0; i--) {
            while(!stack.isEmpty() &&
                    temp[stack.peek()] <= temp[i]) {
                stack.pop();
            }
            ans[i] = stack.isEmpty() ? 0 : stack.peek() - i;
            stack.push(i);
        }
        return ans;
    }
}
