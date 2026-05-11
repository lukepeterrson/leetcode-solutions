import java.util.Arrays;
public class Solution {
    public static int[] twoSum(int[] nums, int target) {
        int sum = 0;
        int x = -1;
        int y = 0;
        int[] pair = new int[2];

        while (sum != target) {
            sum = 0;
            x++;
            for (int i = 1; i < nums.length; i++) {
                y = i;
                sum = nums[x] + nums[y];
                if (sum == target){
                    pair[0] = x;
                    pair[1] = y;
                    return pair;
                }
                else {
                    sum = 0;
                }
            }
        }
     return pair;
    }

    public static void main (String[] args) {
        int[] numbers = {1,2,3};
        int goal = 3;

        int[] answer = twoSum(numbers,goal);

        System.out.println(Arrays.toString(answer));
    }
}